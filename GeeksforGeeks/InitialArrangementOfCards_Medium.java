// https://www.geeksforgeeks.org/problems/card-rotation5834/1?source=explore

class Solution {
  public ArrayList<Integer> rotation(int n) {
    // Code Here

    Deque<Integer> deck = new ArrayDeque<>();

    for (int x = n; x >= 1; x--) {
      deck.addFirst(x);
      int rotations = x % deck.size();
      for (int i = 0; i < rotations; i++) {
        deck.addFirst(deck.removeLast());
      }
    }
    return new ArrayList<>(deck);
  }
}
