package com.example.banknotification;

import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import android.os.Environment;
import android.util.Log; // <--- 로그 출력을 위해 import 추가
import org.json.JSONObject;
import java.io.File;
import java.io.FileWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BankNotificationListener extends NotificationListenerService {

    // 우리won뱅킹 패키지명 (2023년 기준, 실제 앱 패키지 확인 필요)
    private static final String BANK_PACKAGE = "com.wooribank.smart.npib";

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        Log.d("BankNotificationListener", "onNotificationPosted called! Package: " + sbn.getPackageName());
        Log.d("BankNotificationListener", "알림 패키지명: " + sbn.getPackageName());
        // Only target our bank app
        if (!sbn.getPackageName().equals(BANK_PACKAGE)) return;

        String text = null;
        if (sbn.getNotification().extras.containsKey("android.text")) {
            text = sbn.getNotification().extras.getCharSequence("android.text").toString();
        } else if (sbn.getNotification().extras.containsKey("android.bigText")) {
            text = sbn.getNotification().extras.getCharSequence("android.bigText").toString();
        }
        Log.d("BankNotificationListener", "알림 내용: " + text);

        if (text == null || !text.startsWith("[입금]")) return;

        // Parse notification
        BankDeposit deposit = BankDepositParser.parse(text);
        if (deposit == null) return;

        // Save to JSON
        saveDepositToJson(deposit);
    }

    private void saveDepositToJson(BankDeposit deposit) {
        try {
            JSONObject obj = new JSONObject();
            obj.put("type", deposit.type);
            obj.put("sender", deposit.sender);
            obj.put("amount", deposit.amount);
            obj.put("account", deposit.account);
            obj.put("balance", deposit.balance);
            obj.put("date", deposit.date);

            File dir = getExternalFilesDir(null);
            if (dir == null) {
                Log.e("BankNotificationListener", "getExternalFilesDir(null) returned null!");
                return;
            }
            File file = new File(dir, "bank_deposit.json");
            Log.d("BankNotificationListener", "Saving to: " + file.getAbsolutePath());
            FileWriter fw = new FileWriter(file, true);
            fw.write(obj.toString() + "\n"); // each deposit as new line
            fw.close();
            Log.d("BankNotificationListener", "Saved deposit JSON to file!");
        } catch (Exception e) {
            Log.e("BankNotificationListener", "Error saving JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }
}