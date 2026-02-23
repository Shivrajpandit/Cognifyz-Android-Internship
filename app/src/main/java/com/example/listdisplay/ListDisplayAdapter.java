package com.example.listdisplay;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.helloworld.R;

import java.util.List;

/**
 * Custom ArrayAdapter for the List Display task.
 * Inflates list_item.xml and binds icon emoji, item name, and description.
 */
public class ListDisplayAdapter extends ArrayAdapter<ListItem> {

    private final Context context;
    private final List<ListItem> items;

    public ListDisplayAdapter(Context context, List<ListItem> items) {
        super(context, R.layout.list_item, items);
        this.context = context;
        this.items = items;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        // Reuse existing view (ViewHolder pattern for performance)
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context)
                    .inflate(R.layout.list_item, parent, false);
            holder = new ViewHolder();
            holder.tvIcon = convertView.findViewById(R.id.tvItemIcon);
            holder.tvName = convertView.findViewById(R.id.tvItemName);
            holder.tvDesc = convertView.findViewById(R.id.tvItemDesc);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        // Bind data to views
        ListItem item = items.get(position);
        holder.tvIcon.setText(item.getEmoji());
        holder.tvName.setText(item.getName());
        holder.tvDesc.setText(item.getDescription());

        return convertView;
    }

    // ViewHolder pattern to avoid repeated findViewById calls
    static class ViewHolder {
        TextView tvIcon;
        TextView tvName;
        TextView tvDesc;
    }
}
