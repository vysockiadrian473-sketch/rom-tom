package pl.romtom.launcher;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import java.util.*;

public class MainActivity extends Activity {
    private List<ResolveInfo> apps = new ArrayList<>();
    private LinearLayout content;
    private boolean drawer = false;
    private int dp(float v) { return (int)(v * getResources().getDisplayMetrics().density + .5f); }

    @Override public void onCreate(Bundle b) {
        super.onCreate(b);
        if (android.os.Build.VERSION.SDK_INT >= 21) {
            getWindow().setStatusBarColor(Color.rgb(17,45,70));
            getWindow().setNavigationBarColor(Color.rgb(12,31,48));
        }
        Intent q = new Intent(Intent.ACTION_MAIN, null);
        q.addCategory(Intent.CATEGORY_LAUNCHER);
        apps = getPackageManager().queryIntentActivities(q, 0);
        Collections.sort(apps, (a,c) -> a.loadLabel(getPackageManager()).toString()
            .compareToIgnoreCase(c.loadLabel(getPackageManager()).toString()));
        makeLayout();
        showHome();
    }

    private GradientDrawable bg(int a, int b) {
        GradientDrawable d = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{a,b});
        d.setCornerRadius(dp(10)); return d;
    }
    private TextView label(String s,int size,int color) {
        TextView t=new TextView(this); t.setText(s); t.setTextSize(size); t.setTextColor(color);
        t.setGravity(Gravity.CENTER); return t;
    }
    private void makeLayout() {
        LinearLayout root=new LinearLayout(this); root.setOrientation(1);
        root.setBackground(new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(26,91,128),Color.rgb(8,35,62)}));
        setContentView(root);
        LinearLayout head=new LinearLayout(this); head.setGravity(Gravity.CENTER_VERTICAL);
        head.setPadding(dp(22),dp(10),dp(22),dp(10));
        TextView logo=label("Rom&Tom",25,Color.WHITE);
        logo.setTypeface(Typeface.create("sans-serif-light",0)); logo.setGravity(Gravity.CENTER_VERTICAL);
        head.addView(logo,new LinearLayout.LayoutParams(0,dp(48),1));
        head.addView(label("OS 1.0",13,Color.rgb(190,225,238)));
        root.addView(head);
        content=new LinearLayout(this); content.setOrientation(1);
        content.setPadding(dp(18),dp(8),dp(18),dp(8));
        root.addView(content,new LinearLayout.LayoutParams(-1,0,1));
        LinearLayout nav=new LinearLayout(this); nav.setPadding(dp(12),dp(8),dp(12),dp(12));
        nav.setBackgroundColor(Color.argb(220,8,28,48));
        TextView h=navButton("PULPIT"), a=navButton("APLIKACJE");
        h.setOnClickListener(v->showHome()); a.setOnClickListener(v->showDrawer());
        nav.addView(h,new LinearLayout.LayoutParams(0,dp(48),1));
        nav.addView(a,new LinearLayout.LayoutParams(0,dp(48),1)); root.addView(nav);
    }
    private TextView navButton(String s) {
        TextView t=label(s,13,Color.WHITE); t.setTypeface(Typeface.DEFAULT_BOLD);
        t.setBackground(bg(Color.rgb(37,160,190),Color.rgb(24,55,82))); return t;
    }
    private int columns(boolean all) {
        boolean wide=getResources().getConfiguration().orientation==2;
        return all ? (wide?6:4) : (wide?5:4);
    }
    private void showHome() {
        drawer=false; content.removeAllViews();
        TextView title=label("Witaj w Rom&Tom OS",23,Color.WHITE);
        title.setTypeface(Typeface.create("sans-serif-light",0));
        content.addView(title,new LinearLayout.LayoutParams(-1,dp(68)));
        content.addView(label("Klasyczny styl inspirowany TouchWiz ICS",14,Color.rgb(205,231,240)),
            new LinearLayout.LayoutParams(-1,dp(38)));
        GridView grid=new GridView(this); grid.setNumColumns(columns(false));
        grid.setVerticalSpacing(dp(12)); grid.setHorizontalSpacing(dp(8));
        grid.setSelector(android.R.color.transparent); grid.setAdapter(new AppsAdapter(false));
        content.addView(grid,new LinearLayout.LayoutParams(-1,0,1));
        content.addView(label("Dotknij ikony, aby uruchomić aplikację",12,Color.rgb(190,220,232)));
    }
    private void showDrawer() {
        drawer=true; content.removeAllViews();
        TextView title=label("Aplikacje",23,Color.WHITE); title.setGravity(Gravity.CENTER_VERTICAL);
        content.addView(title,new LinearLayout.LayoutParams(-1,dp(58)));
        GridView grid=new GridView(this); grid.setNumColumns(columns(true));
        grid.setVerticalSpacing(dp(12)); grid.setHorizontalSpacing(dp(8));
        grid.setSelector(android.R.color.transparent); grid.setAdapter(new AppsAdapter(true));
        content.addView(grid,new LinearLayout.LayoutParams(-1,0,1));
    }
    // Launcher nie powinien się zamykać przyciskiem Wstecz na pulpicie
    @Override public void onBackPressed() { if(drawer) showHome(); }

    private class AppsAdapter extends BaseAdapter {
        private boolean all;
        AppsAdapter(boolean a){all=a;}
        public int getCount(){return all?apps.size():Math.min(10,apps.size());}
        public Object getItem(int p){return apps.get(p);}
        public long getItemId(int p){return p;}
        public View getView(int p,View old,ViewGroup parent) {
            ResolveInfo info=apps.get(p);
            LinearLayout cell=new LinearLayout(MainActivity.this); cell.setOrientation(1);
            cell.setGravity(Gravity.CENTER); cell.setPadding(dp(4),dp(8),dp(4),dp(8));
            ImageView icon=new ImageView(MainActivity.this);
            icon.setImageDrawable(info.loadIcon(getPackageManager()));
            cell.addView(icon,new LinearLayout.LayoutParams(dp(48),dp(48)));
            TextView name=label(info.loadLabel(getPackageManager()).toString(),12,Color.WHITE);
            name.setMaxLines(2); name.setPadding(0,dp(5),0,0);
            cell.addView(name,new LinearLayout.LayoutParams(-1,dp(40)));
            cell.setOnClickListener(v->{
                Intent i=getPackageManager().getLaunchIntentForPackage(info.activityInfo.packageName);
                if(i!=null) try{startActivity(i);}catch(Exception ignored){}
            });
            return cell;
        }
    }
}
