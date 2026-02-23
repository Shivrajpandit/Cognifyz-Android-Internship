package com.example.fetchanddisplaydata;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.helloworld.R;

import java.util.List;

/**
 * RecyclerView Adapter for Task 5 — Fetch and Display Data.
 * Binds a list of Article objects to item_article.xml cards.
 */
public class ArticleAdapter extends RecyclerView.Adapter<ArticleAdapter.ArticleViewHolder> {

    private List<Article> articles;

    public ArticleAdapter(List<Article> articles) {
        this.articles = articles;
    }

    /** Update the dataset and refresh the list (simulates a data "fetch") */
    public void updateData(List<Article> newArticles) {
        this.articles = newArticles;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ArticleViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the card layout for each item
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_article, parent, false);
        return new ArticleViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ArticleViewHolder holder, int position) {
        // Step 2: Dynamically display data by binding each field
        Article article = articles.get(position);
        holder.tvCategory.setText(article.getCategory().toUpperCase());
        holder.tvReadTime.setText("⏱ " + article.getReadTime());
        holder.tvTitle.setText(article.getTitle());
        holder.tvSummary.setText(article.getSummary());
        holder.tvAuthorAvatar.setText(article.getAuthorEmoji());
        holder.tvAuthor.setText("By " + article.getAuthor());
    }

    @Override
    public int getItemCount() {
        return articles.size();
    }

    /** ViewHolder — holds references to the views in each item card */
    static class ArticleViewHolder extends RecyclerView.ViewHolder {
        TextView tvCategory;
        TextView tvReadTime;
        TextView tvTitle;
        TextView tvSummary;
        TextView tvAuthorAvatar;
        TextView tvAuthor;
        TextView tvReadMore;

        ArticleViewHolder(@NonNull View itemView) {
            super(itemView);
            tvCategory    = itemView.findViewById(R.id.tvCategory);
            tvReadTime    = itemView.findViewById(R.id.tvReadTime);
            tvTitle       = itemView.findViewById(R.id.tvTitle);
            tvSummary     = itemView.findViewById(R.id.tvSummary);
            tvAuthorAvatar= itemView.findViewById(R.id.tvAuthorAvatar);
            tvAuthor      = itemView.findViewById(R.id.tvAuthor);
            tvReadMore    = itemView.findViewById(R.id.tvReadMore);
        }
    }
}
