package com.example.banknotification;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import android.util.Log; // 추가

public class BankDepositParser {

    // Example: [입금] 김민제 1원 1002-462-381***계좌 잔액 2,021210원 09/18 20:53:12
    private static final Pattern PATTERN =
            Pattern.compile("\\[(입금)]\\s+(\\S+)\\s+(\\d+[\\w,]*)\\s+(\\d{4}-\\d{3}-\\d{3}\\*+계좌)\\s+잔액\\s+(\\d+[\\w,]*)\\s+(\\d{2}/\\d{2}\\s+\\d{2}:\\d{2}:\\d{2})");

    public static BankDeposit parse(String text) {
        Matcher m = PATTERN.matcher(text);
        if (m.find() && m.groupCount() == 6) {
            return new BankDeposit(
                    m.group(1), // 입금
                    m.group(2), // 입금자 이름
                    m.group(3), // 입금 금액
                    m.group(4), // 계좌 번호(마스킹)
                    m.group(5), // 잔액
                    m.group(6)  // 날짜
            );
        }
        Log.e("BankDepositParser", "파싱 실패.. 알림 원문: " + text); // ★ 추가된 부분
        return null;
    }
}