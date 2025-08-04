package defpackage;

import android.database.Cursor;
import android.widget.Filter;

/* loaded from: classes.dex */
public final class fx3 extends Filter {
    public ex3 a;

    @Override // android.widget.Filter
    public final CharSequence convertResultToString(Object obj) {
        return ((w2e) this.a).c((Cursor) obj);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    @Override // android.widget.Filter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
        /*
            r3 = this;
            ex3 r3 = r3.a
            w2e r3 = (defpackage.w2e) r3
            if (r4 != 0) goto L9
            java.lang.String r4 = ""
            goto L10
        L9:
            r3.getClass()
            java.lang.String r4 = r4.toString()
        L10:
            tsc r0 = r3.z0
            int r1 = r0.getVisibility()
            r2 = 0
            if (r1 != 0) goto L2c
            int r0 = r0.getWindowVisibility()
            if (r0 == 0) goto L20
            goto L2c
        L20:
            android.app.SearchableInfo r0 = r3.A0     // Catch: java.lang.RuntimeException -> L2c
            android.database.Cursor r3 = r3.g(r0, r4)     // Catch: java.lang.RuntimeException -> L2c
            if (r3 == 0) goto L2c
            r3.getCount()     // Catch: java.lang.RuntimeException -> L2c
            goto L2d
        L2c:
            r3 = r2
        L2d:
            android.widget.Filter$FilterResults r4 = new android.widget.Filter$FilterResults
            r4.<init>()
            if (r3 == 0) goto L3d
            int r0 = r3.getCount()
            r4.count = r0
            r4.values = r3
            goto L42
        L3d:
            r3 = 0
            r4.count = r3
            r4.values = r2
        L42:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx3.performFiltering(java.lang.CharSequence):android.widget.Filter$FilterResults");
    }

    @Override // android.widget.Filter
    public final void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
        ex3 ex3Var = this.a;
        Cursor cursor = ((dx3) ex3Var).c;
        Object obj = filterResults.values;
        if (obj == null || obj == cursor) {
            return;
        }
        ((w2e) ex3Var).b((Cursor) obj);
    }
}
