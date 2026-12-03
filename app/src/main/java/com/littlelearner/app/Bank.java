package com.littlelearner.app;
import android.content.*;import org.json.*;import java.io.*;import java.util.*;
final class Bank {
 static android.content.SharedPreferences prefs(Context c){return c.getSharedPreferences("settings",0);}
 static File file(Context c,String name){return new File(c.getFilesDir(),name);}
 static JSONArray load(Context c){try{File f=file(c,"bank.json");if(f.exists())return new JSONArray(new String(java.nio.file.Files.readAllBytes(f.toPath()),java.nio.charset.StandardCharsets.UTF_8));}catch(Exception e){} JSONArray a=new JSONArray();
 String[] en={"Apple","Banana","Grapes","Mango","Elephant","Cat","Dog","Cow","Car","Bus","Bicycle","Train"};String[] ml={"ആപ്പിൾ","വാഴപ്പഴം","മുന്തിരി","മാങ്ങ","ആന","പൂച്ച","നായ","പശു","കാർ","ബസ്","സൈക്കിൾ","തീവണ്ടി"};String[] p={"🍎","🍌","🍇","🥭","🐘","🐈","🐕","🐄","🚗","🚌","🚲","🚆"};
 for(int i=0;i<en.length;i++){String[] opts=Arrays.copyOfRange(p,i/4*4,i/4*4+4);add(a,en[i],"en-IN",opts,i%4);add(a,ml[i],"ml-IN",opts,i%4);}for(int i=0;i<26;i++){String[] o=new String[4];for(int j=0;j<4;j++)o[j]=""+(char)('A'+(i+j*5)%26);add(a,o[0],"en-IN",o,0);}for(int i=1;i<=10;i++){String[] o=new String[4];for(int j=0;j<4;j++)o[j]=""+((i-1+j*3)%10+1);add(a,o[0],"en-IN",o,0);add(a,o[0],"ml-IN",o,0);}return a;}
 static void add(JSONArray a,String w,String l,String[] p,int r){try{a.put(new JSONObject().put("word",w).put("lang",l).put("pics",new JSONArray(Arrays.asList(p))).put("right",r).put("audio",""));}catch(Exception e){throw new RuntimeException(e);}}
 static void save(Context c,JSONArray a)throws Exception{File f=file(c,"bank.json"),tmp=file(c,"bank.tmp");java.nio.file.Files.write(tmp.toPath(),a.toString().getBytes(java.nio.charset.StandardCharsets.UTF_8));if(!tmp.renameTo(f))throw new IOException("Save failed");}
}
