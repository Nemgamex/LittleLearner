package com.littlelearner.app;
import android.app.*;import android.os.*;import android.speech.tts.*;import android.widget.*;import android.view.*;import android.graphics.Color;import android.media.*;import java.util.*;import java.io.*;
public class Base extends Activity {
 LinearLayout root; TextToSpeech tts; boolean ready; MediaPlayer player; Handler h=new Handler(Looper.getMainLooper());
 public void onCreate(Bundle b){super.onCreate(b);tts=new TextToSpeech(this,s->{ready=s==TextToSpeech.SUCCESS;});}
 int dp(int n){return (int)(n*getResources().getDisplayMetrics().density);}
 void layout(boolean scroll){root=new LinearLayout(this);root.setOrientation(1);root.setPadding(dp(16),dp(16),dp(16),dp(16));root.setBackgroundColor(0xfffff6df);if(scroll){ScrollView sv=new ScrollView(this);sv.addView(root);setContentView(sv);}else setContentView(root);}
 TextView label(String s,int size){TextView v=new TextView(this);v.setText(s);v.setTextSize(size);v.setTextColor(0xff26334a);v.setGravity(Gravity.CENTER);root.addView(v);return v;}
 Button button(String s,Runnable r){Button b=new Button(this);b.setText(s);b.setTextSize(18);b.setAllCaps(false);root.addView(b);b.setOnClickListener(v->r.run());return b;}
 void stopAudio(){if(tts!=null)tts.stop();if(player!=null){player.release();player=null;}}
 boolean voice(String lang){return ready&&tts.setLanguage(Locale.forLanguageTag(lang))>=TextToSpeech.LANG_AVAILABLE;}
 void say(String text,String lang){stopAudio();if(voice(lang)){tts.setSpeechRate(Bank.prefs(this).getFloat("speed",.8f));tts.speak(text,TextToSpeech.QUEUE_FLUSH,null,"say");}else Toast.makeText(this,"Voice unavailable: "+lang,Toast.LENGTH_SHORT).show();}
 boolean audio(String name){if(name.isEmpty())return false;try{stopAudio();player=new MediaPlayer();player.setDataSource(Bank.file(this,name).getAbsolutePath());player.prepare();player.start();return true;}catch(Exception e){return false;}}
 @Override protected void onPause(){super.onPause();stopAudio();}
 @Override protected void onDestroy(){h.removeCallbacksAndMessages(null);stopAudio();if(tts!=null)tts.shutdown();super.onDestroy();}
}
