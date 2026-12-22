import java.util.*;

public class Printer {

    static class Slot {
        char ch;
        boolean locked;
        boolean marker;

        Slot(char ch, boolean locked, boolean marker) {
            this.ch = ch;
            this.locked = locked;
            this.marker = marker;
        }
    }

    static class DeletedChar {
        int pos;
        Slot slot;

        DeletedChar(int pos, Slot slot) {
            this.pos = pos;
            this.slot = slot;
        }
    }

    static class Step {
        String kind; // "APPEND", "UPPER", "MARKER", "DEL", "LOCK", "ERASE"
        char addedChar;
        int idx;
        DeletedChar removedOne;
        List<DeletedChar> removedMany;

        Step(String kind) {
            this.kind = kind;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) {
            sc.close();
            return;
        }

        int n = sc.nextInt();
        List<Slot> tape = new ArrayList<>();
        Deque<Step> history = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            String cmd = sc.next();

            if (cmd.equals("PRINT")) {
                char c = sc.next().charAt(0);

                if (c == '#') {
                    tape.add(new Slot('#', false, true));
                    Step st = new Step("MARKER");
                    history.push(st);
                } else if (c >= 'a' && c <= 'z') {
                    tape.add(new Slot(c, false, false));
                    Step st = new Step("APPEND");
                    st.addedChar = c;
                    history.push(st);
                } else if (c >= 'A' && c <= 'Z') {
                    int delPos = findRightmostUnlocked(tape);
                    DeletedChar gone = null;
                    if (delPos != -1) {
                        gone = new DeletedChar(delPos, tape.remove(delPos));
                    }
                    tape.add(new Slot(c, false, false));

                    Step st = new Step("UPPER");
                    st.addedChar = c;
                    st.removedOne = gone;
                    history.push(st);
                } else if (c == '~') {
                    int delPos = findRightmostUnlocked(tape);
                    if (delPos != -1) {
                        Slot removed = tape.remove(delPos);
                        Step st = new Step("DEL");
                        st.removedOne = new DeletedChar(delPos, removed);
                        history.push(st);
                    }
                }

            } else if (cmd.equals("BACKSPACE")) {
                int delPos = findRightmostUnlocked(tape);
                if (delPos != -1) {
                    Slot removed = tape.remove(delPos);
                    Step st = new Step("DEL");
                    st.removedOne = new DeletedChar(delPos, removed);
                    history.push(st);
                }

            } else if (cmd.equals("LOCK")) {
                int target = findRightmostChar(tape);
                if (target != -1) {
                    Slot s = tape.get(target);
                    s.locked = !s.locked;
                    Step st = new Step("LOCK");
                    st.idx = target;
                    history.push(st);
                }

            } else if (cmd.equals("ERASE")) {
                int k = sc.nextInt();
                List<DeletedChar> deletedList = new ArrayList<>();

                for (int stepCount = 0; stepCount < k; stepCount++) {
                    int delPos = findRightmostUnlocked(tape);
                    if (delPos == -1) break;
                    Slot removed = tape.remove(delPos);
                    deletedList.add(new DeletedChar(delPos, removed));
                }

                if (!deletedList.isEmpty()) {
                    Step st = new Step("ERASE");
                    st.removedMany = deletedList;
                    history.push(st);
                }

            } else if (cmd.equals("UNDO")) {
                if (!history.isEmpty()) {
                    Step last = history.pop();
                    undoStep(tape, last);
                }
            }
        }

        StringBuilder out = new StringBuilder();
        for (Slot s : tape) {
            if (!s.marker) {
                out.append(s.ch);
            }
        }

        System.out.println(out.toString());
        sc.close();
    }

    static int findRightmostUnlocked(List<Slot> tape) {
        for (int i = tape.size() - 1; i >= 0; i--) {
            Slot s = tape.get(i);
            if (s.marker) return -1;
            if (!s.locked) return i;
        }
        return -1;
    }

    static int findRightmostChar(List<Slot> tape) {
        for (int i = tape.size() - 1; i >= 0; i--) {
            Slot s = tape.get(i);
            if (s.marker) return -1;
            return i;
        }
        return -1;
    }

    static void undoStep(List<Slot> tape, Step st) {
        if (st.kind.equals("APPEND") || st.kind.equals("MARKER")) {
            if (!tape.isEmpty()) {
                tape.remove(tape.size() - 1);
            }
        } else if (st.kind.equals("UPPER")) {
            if (!tape.isEmpty()) {
                tape.remove(tape.size() - 1);
            }
            if (st.removedOne != null) {
                tape.add(st.removedOne.pos, st.removedOne.slot);
            }
        } else if (st.kind.equals("DEL")) {
            if (st.removedOne != null) {
                tape.add(st.removedOne.pos, st.removedOne.slot);
            }
        } else if (st.kind.equals("LOCK")) {
            Slot s = tape.get(st.idx);
            s.locked = !s.locked;
        } else if (st.kind.equals("ERASE")) {
            // restore in reverse order of removal so indices line up cleanly
            for (int i = st.removedMany.size() - 1; i >= 0; i--) {
                DeletedChar dc = st.removedMany.get(i);
                tape.add(dc.pos, dc.slot);
            }
        }
    }
}