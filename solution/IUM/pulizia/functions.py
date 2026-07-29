import hashlib

# Generazione di un `_id` unico per ogni recensione
def generate_unique_id(row):
    unique_string = f"{row['movie_title']}_{row['critic_name']}_{row['review_date']}_{row['review_content']}"
    return hashlib.md5(unique_string.encode()).hexdigest()
