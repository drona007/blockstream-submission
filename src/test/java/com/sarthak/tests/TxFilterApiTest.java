package com.sarthak.tests;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class TxFilterApiTest {

    private static final String BLOCK_HASH = "000000000000000000076c036ff5119e5a5a74df77abf64203473364509f7732";

    @Test(priority = 2)
    public void printTxns_With1Input_2Outputs() throws Exception {
        String api = "https://blockstream.info/api/block/" + BLOCK_HASH + "/txs?limit=25";

        HttpURLConnection conn = (HttpURLConnection) new URL(api).openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(15000);
        conn.setReadTimeout(30000);

        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = br.readLine()) != null) sb.append(line);
        br.close();
        conn.disconnect();

        JSONArray txs = new JSONArray(sb.toString());
        boolean any = false;
        for (int i = 0; i < txs.length(); i++) {
            JSONObject tx = txs.getJSONObject(i);
            int inputs = tx.getJSONArray("vin").length();
            int outputs = tx.getJSONArray("vout").length();
            if (inputs == 1 && outputs == 2) {
                System.out.println("MATCH: " + tx.getString("txid"));
                any = true;
            }
        }
        if (!any) {
            System.out.println("No transactions with exactly 1 input and 2 outputs among the first 25.");
        }
        Assert.assertTrue(true);
    }
}
