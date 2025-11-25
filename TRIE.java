public class TRIE {
    /// динамический список
       static class MyList<T> {
        private Object[] arr = new Object[10];
        private int size = 0;
/// добавление элемента
        public void add(T value) {
            if (size == arr.length) grow();
            arr[size++] = value;
        }
/// получение элемента по индексу
        @SuppressWarnings("unchecked")
        public T get(int index) {
            return (T) arr[index];
        }
/// получение размера списка
        public int size() {
            return size;
        }
/// увеличение массива
        private void grow() {
            Object[] newarr = new Object[arr.length * 2];
            System.arraycopy(arr, 0, newarr, 0, arr.length);
            arr = newarr;
        }
    }
/// узел дерева
    static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean wordEnd = false;
    }
/// дерево
    static class Trie {
        private final TrieNode root = new TrieNode();

///вставка слова
        public void insert(String word) {
            TrieNode node = root;
            for (int i = 0; i < word.length(); i++) {
                char ch = word.charAt(i);
                int idx = ch - 'a';
                if (idx < 0 || idx >= 26) {
                    System.out.println("Ошибка: символ '" + ch + "' нельзя использоватью. ");
                    System.exit(1);
                }
                if (node.children[idx] == null)
                    node.children[idx] = new TrieNode();
                node = node.children[idx];
            }
            node.wordEnd = true;
        }
/// проверка наличия слова
        public boolean contains(String word) {
            TrieNode node = findNode(word);
            return node != null && node.wordEnd;
        }
/// проверка существования слов с данным префиксом
        public boolean startsWith(String prefix) {
            return findNode(prefix) != null;
        }
/// получение всех слов по префиксу
        public MyList<String> getByPrefix(String prefix) {
            MyList<String> result = new MyList<>();
            TrieNode start = findNode(prefix);
            if (start == null) return result;
            StringBuilder sb = new StringBuilder(prefix);
            dfs(start, sb, result);
            return result;
        }
/// поиск узла по строке 
        private TrieNode findNode(String s) {
            TrieNode node = root;
            for (int i = 0; i < s.length(); i++) {
                char ch = s.charAt(i);
                int idx = ch - 'a';
                if (idx < 0 || idx >= 26)
                    return null;
                if (node.children[idx] == null)
                    return null;
                node = node.children[idx];
            }
            return node;
        }
/// DFS для сбора слов 
        private void dfs(TrieNode node, StringBuilder sb, MyList<String> result) {
            if (node.wordEnd) {
                result.add(sb.toString());
            }
            for (int i = 0; i < 26; i++) {
                if (node.children[i] != null) {
                    sb.append((char) ('a' + i));
                    dfs(node.children[i], sb, result);
                    sb.deleteCharAt(sb.length() - 1);
                }
            }
        }
    }
/// главная функция
    public static void main(String[] args) {
        Trie trie = new Trie();
        /// проверка работы
        /// вставка слов
        trie.insert("banana");
        trie.insert("band");
        trie.insert("bandana");
        trie.insert("ball");
        trie.insert("bat");
        trie.insert("bar");
        trie.insert("basket");
        trie.insert("batman");
        /// проверка наличия слов
        System.out.println("Проверка наличия слов:");
        System.out.println("contains('band'): " + trie.contains("band"));
        System.out.println("contains('banda'): " + trie.contains("banda"));
        System.out.println("contains('batman'): " + trie.contains("batman"));
        System.out.println("contains('ball'): " + trie.contains("ball"));   
        System.out.println("contains('banana'): " + trie.contains("banana"));
        System.out.println("contains('basketball'): " + trie.contains("basketball"));
        /// проверка существования слов с данным префиксом
        System.out.println("Проверка префиксов:");
        System.out.println("startsWith('ba'): " + trie.startsWith("ba"));
        System.out.println("startsWith('ban'): " + trie.startsWith("ban"));
        System.out.println("startsWith('bat'): " + trie.startsWith("bat"));
        System.out.println("startsWith('cat'): " + trie.startsWith("cat"));
        /// получение всех слов по префиксу
        System.out.println("Получение слов по префиксу 'ba':");
        MyList<String> list1 = trie.getByPrefix("ba");
        for (int i = 0; i < list1.size(); i++) {
            System.out.println(list1.get(i));
        }  
    }
}
