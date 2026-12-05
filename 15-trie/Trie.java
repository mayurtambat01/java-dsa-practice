public class Trie {
    
    private TrieNode root;

    Trie(){
        root = new TrieNode('\0');
    }

    public void insert(String word){
        insert(root,word);
    }
    private void insert(TrieNode root,String word){
        if(word.length()==0){
            root.isTerminated = true;
            return;
        }
        int childIndex = word.charAt(0) - 'a';
        TrieNode child = root.children[childIndex];
        if(child==null){
            child = new TrieNode(word.charAt(0));
            root.children[childIndex] = child;
            root.childCount++;
        }
        insert(child, word.substring(1));
    }

    public boolean search(String word){
        return search(root,word);
    }
    private boolean search(TrieNode root,String word){
        if(word.length()==0){
            return root.isTerminated;
        }
        int childIndex = word.charAt(0) - 'a';
        TrieNode child = root.children[childIndex];
        if(child==null){
            return false;
        }
        return search(child,word.substring(1));
    }

    public void delete(String word){
        delete(root,word);
    }
    private void delete(TrieNode root,String word){
        if(word.length()==0){
            root.isTerminated = true;
            return;
        }
        int childIndex = word.charAt(0) - 'a';
        TrieNode child = root.children[childIndex];
        if(child==null){
            return;
        }
        delete(child, word.substring(1));
        if(!root.isTerminated && child.childCount==0){
            root.children[childIndex] = null;
            child = null;
            root.childCount--;
        }
    }

    public static void main(String[] args){
        Trie t = new Trie();
        t.insert("pranav");
        t.insert("mayur");
        System.out.println("pranav name Appears: "+t.search("pranav"));
        System.out.println("mayur name Appears "+t.search("mayur"));
        t.delete("pranav");
        t.delete("mayur");
        System.out.println("pranav name Appears: "+t.search("pranav"));
        System.out.println("mayur name Appears "+t.search("mayur"));
    }
}
class TrieNode{
    char data;
    boolean isTerminated;
    TrieNode children[];
    int childCount;

    TrieNode(char data){
        this.data = data;
        isTerminated = false;
        children = new TrieNode[26];
        childCount = 0;
    }
}