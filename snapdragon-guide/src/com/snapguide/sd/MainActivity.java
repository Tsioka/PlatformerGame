package com.snapguide.sd;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseExpandableListAdapter;
import android.widget.ExpandableListView;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;

public class MainActivity extends Activity {

    private static final int[] FILTERS = {0, 8, 7, 6};

    private ArrayList<Chip> chips;
    private LinearLayout filterRow;
    private ChipAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        chips = ChipData.all();

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(getColor(R.color.bg));
        int pad = dp(16);
        root.setPadding(pad, pad, pad, dp(8));

        TextView title = new TextView(this);
        title.setText(R.string.app_name);
        title.setTextSize(TypedValue.COMPLEX_UNIT_SP, 26);
        title.setTypeface(Typeface.DEFAULT_BOLD);
        title.setTextColor(getColor(R.color.text));
        root.addView(title);

        TextView subtitle = new TextView(this);
        subtitle.setText(R.string.subtitle);
        subtitle.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
        subtitle.setTextColor(getColor(R.color.text_dim));
        subtitle.setPadding(0, dp(4), 0, dp(8));
        root.addView(subtitle);

        filterRow = new LinearLayout(this);
        filterRow.setOrientation(LinearLayout.HORIZONTAL);
        for (int i = 0; i < FILTERS.length; i++) {
            final int f = FILTERS[i];
            TextView b = new TextView(this);
            b.setText(f == 0 ? R.string.filter_all
                    : f == 8 ? R.string.filter_t8
                    : f == 7 ? R.string.filter_t7 : R.string.filter_t6);
            b.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
            b.setPadding(dp(16), dp(8), dp(16), dp(8));
            b.setGravity(Gravity.CENTER);
            b.setTag(f);
            b.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    applyFilter(f);
                }
            });
            filterRow.addView(b);
            LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) b.getLayoutParams();
            lp.rightMargin = dp(8);
            b.setLayoutParams(lp);
        }
        root.addView(filterRow);

        ExpandableListView list = new ExpandableListView(this);
        adapter = new ChipAdapter();
        list.setAdapter(adapter);
        list.setGroupIndicator(null);
        list.setDivider(null);
        list.setChildDivider(null);
        list.setPadding(0, dp(8), 0, 0);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        root.addView(list, lp);

        setContentView(root);
        applyFilter(0);
    }

    private void applyFilter(int tier) {
        ArrayList<Chip> filtered = new ArrayList<Chip>();
        for (Chip c : chips) {
            if (tier == 0 || c.tier == tier) filtered.add(c);
        }
        adapter.setData(filtered);
        for (int i = 0; i < filterRow.getChildCount(); i++) {
            TextView b = (TextView) filterRow.getChildAt(i);
            boolean on = ((Integer) b.getTag()) == tier;
            b.setBackgroundResource(on ? R.drawable.filter_bg_on : R.drawable.filter_bg);
            b.setTextColor(on ? Color.rgb(20, 20, 24) : getColor(R.color.text_dim));
        }
    }

    private int tierColor(int tier) {
        if (tier == 8) return getColor(R.color.tier8);
        if (tier == 7) return getColor(R.color.tier7);
        return getColor(R.color.tier6);
    }

    private int dp(int v) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, v,
                getResources().getDisplayMetrics());
    }

    private class ChipAdapter extends BaseExpandableListAdapter {

        private ArrayList<Chip> data = new ArrayList<Chip>();

        void setData(ArrayList<Chip> d) {
            data = d;
            notifyDataSetChanged();
        }

        @Override
        public int getGroupCount() {
            return data.size();
        }

        @Override
        public int getChildrenCount(int groupPosition) {
            return 1;
        }

        @Override
        public Object getGroup(int groupPosition) {
            return data.get(groupPosition);
        }

        @Override
        public Object getChild(int groupPosition, int childPosition) {
            return data.get(groupPosition);
        }

        @Override
        public long getGroupId(int groupPosition) {
            return groupPosition;
        }

        @Override
        public long getChildId(int groupPosition, int childPosition) {
            return childPosition;
        }

        @Override
        public boolean hasStableIds() {
            return false;
        }

        @Override
        public View getGroupView(int groupPosition, boolean isExpanded, View convertView, ViewGroup parent) {
            Chip chip = data.get(groupPosition);
            LinearLayout row = new LinearLayout(MainActivity.this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setBackgroundResource(R.drawable.filter_bg);
            int p = dp(12);
            row.setPadding(p, p, p, p);

            TextView badge = new TextView(MainActivity.this);
            badge.setText(String.valueOf(chip.tier));
            badge.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            badge.setTypeface(Typeface.DEFAULT_BOLD);
            badge.setTextColor(Color.rgb(15, 17, 21));
            badge.setGravity(Gravity.CENTER);
            badge.setBackgroundResource(chip.tier == 8 ? R.drawable.badge_t8
                    : chip.tier == 7 ? R.drawable.badge_t7 : R.drawable.badge_t6);
            row.addView(badge, new LinearLayout.LayoutParams(dp(34), dp(34)));

            LinearLayout col = new LinearLayout(MainActivity.this);
            col.setOrientation(LinearLayout.VERTICAL);

            TextView name = new TextView(MainActivity.this);
            name.setText(chip.name);
            name.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            name.setTypeface(Typeface.DEFAULT_BOLD);
            name.setTextColor(getColor(R.color.text));
            col.addView(name);

            TextView sub = new TextView(MainActivity.this);
            sub.setText(Chip.tierLabel(chip.tier) + "  •  " + chip.year);
            sub.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
            sub.setTextColor(getColor(R.color.text_dim));
            sub.setPadding(0, dp(2), 0, 0);
            col.addView(sub);

            LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            clp.leftMargin = dp(12);
            row.addView(col, clp);

            TextView arrow = new TextView(MainActivity.this);
            arrow.setText(isExpanded ? "▾" : "▸");
            arrow.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16);
            arrow.setTextColor(tierColor(chip.tier));

            LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            alp.leftMargin = dp(12);
            row.addView(arrow, alp);

            LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            rlp.bottomMargin = dp(8);
            row.setLayoutParams(rlp);
            return row;
        }

        @Override
        public View getChildView(int groupPosition, int childPosition, boolean isLastChild,
                                 View convertView, ViewGroup parent) {
            Chip chip = data.get(groupPosition);

            LinearLayout box = new LinearLayout(MainActivity.this);
            box.setOrientation(LinearLayout.VERTICAL);
            int p = dp(14);
            box.setPadding(dp(16), 0, dp(8), dp(12));
            box.setBackgroundResource(R.drawable.filter_bg);
            box.setBackgroundColor(Color.TRANSPARENT);

            box.addView(kv("Process", chip.process));
            box.addView(kv("CPU", chip.cpu));
            box.addView(kv("GPU", chip.gpu));

            TextView head = new TextView(MainActivity.this);
            head.setText(R.string.phones_heading);
            head.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
            head.setTypeface(Typeface.DEFAULT_BOLD);
            head.setTextColor(tierColor(chip.tier));
            head.setPadding(0, dp(10), 0, dp(4));
            box.addView(head);

            for (String phone : chip.phones) {
                TextView t = new TextView(MainActivity.this);
                t.setText("•  " + phone);
                t.setTextSize(TypedValue.COMPLEX_UNIT_SP, 14);
                t.setTextColor(getColor(R.color.text));
                t.setPadding(dp(6), dp(2), 0, dp(2));
                box.addView(t);
            }

            LinearLayout wrap = new LinearLayout(MainActivity.this);
            wrap.setOrientation(LinearLayout.VERTICAL);
            wrap.setPadding(dp(24), 0, dp(4), 0);
            GradientDrawable bgd = new GradientDrawable();
            bgd.setColor(0xFF1B1E24);
            bgd.setCornerRadius(dp(10));
            wrap.setBackground(bgd);
            wrap.addView(box, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            return wrap;
        }

        private View kv(String k, String v) {
            LinearLayout l = new LinearLayout(MainActivity.this);
            l.setOrientation(LinearLayout.HORIZONTAL);
            TextView key = new TextView(MainActivity.this);
            key.setText(k);
            key.setTextSize(TypedValue.COMPLEX_UNIT_SP, 12);
            key.setTextColor(getColor(R.color.text_dim));
            key.setLayoutParams(new LinearLayout.LayoutParams(dp(70), ViewGroup.LayoutParams.WRAP_CONTENT));
            l.addView(key);
            TextView val = new TextView(MainActivity.this);
            val.setText(v);
            val.setTextSize(TypedValue.COMPLEX_UNIT_SP, 13);
            val.setTextColor(getColor(R.color.text));
            l.addView(val, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.topMargin = dp(6);
            l.setLayoutParams(lp);
            return l;
        }

        @Override
        public boolean isChildSelectable(int groupPosition, int childPosition) {
            return false;
        }
    }
}
