package segmenttree;

class SegmentTree {

    int n;          // số phần tử
    long[] st;      // segment tree (lưu tổng)

    SegmentTree(int[] a) {
        n = a.length;
        st = new long[4 * n];      // đủ dùng cho segment tree
        build(1, 0, n - 1, a);
    }

    // build cây
    void build(int id, int l, int r, int[] a) {
        if (l == r) {              // node lá
            st[id] = a[l];
            return;
        }
        int m = (l + r) / 2;
        build(id * 2, l, m, a);
        build(id * 2 + 1, m + 1, r, a);
        st[id] = st[id * 2] + st[id * 2 + 1];
    }

    // update a[pos] = val
    void update(int pos, int val) {
        update(1, 0, n - 1, pos, val);
    }

    void update(int id, int l, int r, int pos, int val) {
        if (l == r) {              // đúng vị trí cần sửa
            st[id] = val;
            return;
        }
        int m = (l + r) / 2;
        if (pos <= m) update(id * 2, l, m, pos, val);
        else update(id * 2 + 1, m + 1, r, pos, val);
        st[id] = st[id * 2] + st[id * 2 + 1];
    }

    // query sum [ql, qr]
    long query(int ql, int qr) {
        return query(1, 0, n - 1, ql, qr);
    }

    // id: node, l-r: segment, ql-qr: query
    long query(int id, int l, int r, int ql, int qr) {
        if (qr < l || r < ql) return 0;          // không giao
        if (ql <= l && r <= qr) return st[id];   // nằm trọn
        int m = (l + r) / 2;
        return query(id * 2, l, m, ql, qr)
             + query(id * 2 + 1, m + 1, r, ql, qr);
    }
}
