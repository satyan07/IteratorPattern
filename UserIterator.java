package IteratorDesign;

import java.util.List;

public class UserIterator implements Iterator<List<String>> {
    private int limit = 1;
    private int offset = 0;;
    private List<String> curr;
    private List<String> libList;

    UserIterator(int limit) {
        this.limit = limit;
        this.libList = List.of("A", "B", "C", "D", "E", "F", "G", "H");
        this.curr = populateList(libList, limit, offset);
    }

    private List<String> populateList(List<String> parentList, int limit, int offset) {
        int start = (offset) * limit;
        int end = Math.min(start + limit, parentList.size());
        if (start > parentList.size()) {
            return List.of();
        }
        return parentList.subList(start, end);
    }

    @Override
    public boolean hasNext() {
        if (!this.curr.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public List<String> next() {
        List<String> result = this.curr;
        offset += limit;
        this.curr = populateList(this.libList, limit, offset);
        return result;

    }
}
