package com.gtaguniversal.inspired;
import android.app.*; import android.os.*; import android.graphics.Color; import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable; import android.view.*; import android.widget.*; import java.util.*;

public class MainActivity extends Activity {
 int bg=0xff101117, card=0xff20222d, accent=0xffa78bfa; LinearLayout page;
 public void onCreate(Bundle b){super.onCreate(b);getWindow().getDecorView().setSystemUiVisibility(5894|1024|512);
  LinearLayout root=new LinearLayout(this);root.setOrientation(1);root.setPadding(22,18,22,16);root.setBackgroundColor(bg);setContentView(root);
  TextView h=txt("GTAG  /  UNIVERSAL",23,Color.WHITE,true);root.addView(h);TextView sub=txt("QUEST COMPANION  •  ORIGINAL BUILD",11,accent,true);root.addView(sub);
  page=new LinearLayout(this);page.setOrientation(1);root.addView(page,new LinearLayout.LayoutParams(-1,0,1));
  LinearLayout nav=new LinearLayout(this);root.addView(nav);tab(nav,"HOME",this::home);tab(nav,"MODS",this::mods);tab(nav,"ADB",this::adb);tab(nav,"SPAWNER",this::spawner);tab(nav,"GAMES",this::games);home();
 }
 TextView txt(String s,int z,int c,boolean bold){TextView t=new TextView(this);t.setText(s);t.setTextSize(z);t.setTextColor(c);if(bold)t.setTypeface(null,Typeface.BOLD);return t;}
 GradientDrawable bg(){GradientDrawable d=new GradientDrawable();d.setColor(card);d.setCornerRadius(18);return d;}
 void tab(LinearLayout p,String s,Runnable r){Button b=new Button(this);b.setText(s);b.setTextSize(10);b.setTextColor(-1);b.setAllCaps(false);b.setBackgroundTintList(android.content.res.ColorStateList.valueOf(card));b.setOnClickListener(v->r.run());p.addView(b,new LinearLayout.LayoutParams(0,50,1));}
 void header(String h,String d){page.removeAllViews();page.addView(txt(h,24,-1,true));TextView t=txt(d,12,0xffb7b8c8,false);t.setPadding(0,5,0,14);page.addView(t);}
 void item(String h,String d){LinearLayout x=new LinearLayout(this);x.setOrientation(1);x.setPadding(14,12,14,12);x.setBackground(bg());x.addView(txt(h,15,-1,true));TextView t=txt(d,12,0xffb7b8c8,false);t.setPadding(0,5,0,0);x.addView(t);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.setMargins(0,0,0,8);page.addView(x,lp);}
 void home(){header("Dashboard","Standalone Quest companion for Quest 2, Quest 3 and Quest 3S.");item("Original interface","Inspired by the reference app's broad structure: ADB, overlay-style controls, categories and safety actions. No code or mod implementations copied.");item("Honest compatibility","System-level controls, game-specific movement and spawning are different capabilities. Unsupported games will be shown as unsupported.");item("Safety","Use only with your own headset and games where modifications are permitted.");}
 void mods(){header("Mod Library","Original feature catalogue. Game-affecting entries require a verified game adapter.");for(ModDefinition m:ModCatalog.all()){item(m.name,m.category+" • "+m.description);}}
 void adb(){header("Wireless ADB","Pairing requires the Quest Wireless Debugging secure pairing protocol.");item("Status: not connected","No false connected state. This source defines an authenticated transport boundary but does not yet contain the pairing implementation.");item("Pairing details","Use the Quest Developer settings to enable Wireless Debugging. Pairing port and connect port are distinct; the six-digit code is sensitive.");item("Why not fake it?","A working implementation needs a vetted ADB pairing library and device testing. Shell commands must only run after authenticated pairing.");}
 void spawner(){header("Asset Spawner","Browse and request objects only where a game exposes a supported spawn interface.");item("Asset catalogue","Asset files can be indexed and previewed, but a Unity prefab generally must be instantiated by the running game's engine.");item("Spawn action","Not enabled without a verified game spawn API. No asset is injected into another app by this companion alone.");}
 void games(){header("Game Integrations","One APK can host multiple adapters; each game needs its own compatible interface.");item("Generic adapter","No universal movement or spawn API exists across all fangames.");item("Adapter contract","The source includes a GameAdapter interface for supported movement controls and spawn requests.");item("Next integration","Add a game adapter only after confirming that game's documented API, supported plugin mechanism or built-in debug interface.");}
}
