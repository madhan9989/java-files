package com.example.app;

import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ChatActivity extends AppCompatActivity {

    private RecyclerView rvMessages;
    private EditText etMessage, etSenderId, etReceiverId;
    private Button btnSend, btnStartChat;

    private MessageAdapter adapter;
    private List<Message> messageList;

    private String senderId = "", receiverId = "";

    private RequestQueue requestQueue;

    private Handler handler = new Handler();
    private Runnable runnable;

    private static final int POLL_INTERVAL = 3000; // milliseconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);

        rvMessages = findViewById(R.id.rvMessages);
        etMessage = findViewById(R.id.etMessage);
        etSenderId = findViewById(R.id.etSenderId);       // ✅ updated
        etReceiverId = findViewById(R.id.etReceiverId);   // ✅ updated
        btnSend = findViewById(R.id.btnSend);
        btnStartChat = findViewById(R.id.btnStartChat);

        messageList = new ArrayList<>();
        adapter = new MessageAdapter(this, messageList, senderId); // senderId will be assigned on chat start
        rvMessages.setLayoutManager(new LinearLayoutManager(this));
        rvMessages.setAdapter(adapter);

        requestQueue = Volley.newRequestQueue(this);

        btnSend.setOnClickListener(v -> {
            String messageText = etMessage.getText().toString().trim();
            if (!TextUtils.isEmpty(messageText) && !senderId.isEmpty() && !receiverId.isEmpty()) {
                sendMessage(messageText);
                etMessage.setText("");
            } else {
                Toast.makeText(this, "Enter Sender ID, Receiver ID and Message", Toast.LENGTH_SHORT).show();
            }
        });

        btnStartChat.setOnClickListener(v -> {
            senderId = etSenderId.getText().toString().trim();     // ✅ updated
            receiverId = etReceiverId.getText().toString().trim(); // ✅ updated
            if (TextUtils.isEmpty(senderId) || TextUtils.isEmpty(receiverId)) {
                Toast.makeText(this, "Please enter both Sender ID and Receiver ID", Toast.LENGTH_SHORT).show();
            } else {
                adapter = new MessageAdapter(this, messageList, senderId); // ✅ re-init with current senderId
                rvMessages.setAdapter(adapter);
                startPollingMessages();
            }
        });
    }

    private void startPollingMessages() {
        if (runnable != null) handler.removeCallbacks(runnable); // stop previous if any

        runnable = new Runnable() {
            @Override
            public void run() {
                fetchMessages();
                handler.postDelayed(this, POLL_INTERVAL);
            }
        };
        handler.post(runnable);
    }

    private void stopPollingMessages() {
        if (runnable != null) handler.removeCallbacks(runnable);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        stopPollingMessages();
    }

    private void fetchMessages() {
        if (TextUtils.isEmpty(senderId) || TextUtils.isEmpty(receiverId)) return;

        String url = "http://192.168.4.51/nutrigrowth/getMessages.php?user1=" + senderId + "&user2=" + receiverId;

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        if (jsonObject.getBoolean("success")) {
                            JSONArray messagesArray = jsonObject.getJSONArray("messages");
                            messageList.clear();
                            for (int i = 0; i < messagesArray.length(); i++) {
                                JSONObject msgObj = messagesArray.getJSONObject(i);
                                Message message = new Message(
                                        msgObj.getString("id"),
                                        msgObj.getString("senderId"),
                                        msgObj.getString("receiverId"),
                                        msgObj.getString("messageText"),
                                        msgObj.getString("timestamp")
                                );
                                messageList.add(message);
                            }
                            adapter.notifyDataSetChanged();
                            rvMessages.scrollToPosition(messageList.size() - 1);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(ChatActivity.this, "Error parsing messages", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(ChatActivity.this, "Error fetching messages", Toast.LENGTH_SHORT).show());

        requestQueue.add(request);
    }

    private void sendMessage(String messageText) {
        String url = "http://192.168.4.51/nutrigrowth/sendMessage.php";

        StringRequest postRequest = new StringRequest(Request.Method.POST, url,
                response -> {
                    // Optionally handle response
                },
                error -> Toast.makeText(ChatActivity.this, "Failed to send message", Toast.LENGTH_SHORT).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("senderId", senderId);     // ✅ updated
                params.put("receiverId", receiverId); // ✅ updated
                params.put("messageText", messageText);
                return params;
            }
        };

        requestQueue.add(postRequest);
    }
}
