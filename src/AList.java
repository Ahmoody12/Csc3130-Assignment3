public class AList {
        Song[] data = new Song[6];
        int size = 0;
        // Adds a song to the last node.
        public void addy(Song p) {
            data[size] = p;
            size++;
        }
        // Removes a node and shifts all nodes left
        public void removy(int pos) {
            for (int i = pos; i < size; i++) {
                data[i] = data[i + 1];
            }
            size--;
        }
        //Returns all the songs in the list
        public String toString() {
            if (size == 0){
                return 0;
            }
            String result;
            for (int i = 0; i < size; i++) {
                result += data[i] + "\n";
            }
            return result;
        }
    }
