package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class i62 implements Serializable {
    public final /* synthetic */ int a = 0;
    public final Serializable b;
    public final ArrayList c;

    public i62(mn mnVar) {
        this.b = (String) mnVar.b;
        this.c = (zy) mnVar.c;
    }

    public static void e(md4 md4Var) {
        int iOrdinal = md4Var.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            return;
        }
        throw new IllegalStateException("Unexpected value: " + md4Var);
    }

    public void a(h62 h62Var, md4 md4Var) {
        d(md4Var).add(h62Var);
        e(md4Var);
    }

    public i62 b(boolean z) {
        ArrayList arrayList = (ArrayList) this.b;
        List listUnmodifiableList = z ? Collections.unmodifiableList(arrayList) : new ArrayList(arrayList);
        ArrayList arrayList2 = this.c;
        return new i62(listUnmodifiableList, z ? Collections.unmodifiableList(arrayList2) : new ArrayList(arrayList2));
    }

    public int c(md4 md4Var) {
        return d(md4Var).size();
    }

    public ArrayList d(md4 md4Var) {
        int iOrdinal = md4Var.ordinal();
        if (iOrdinal == 0) {
            return (ArrayList) this.b;
        }
        if (iOrdinal == 1) {
            return this.c;
        }
        throw new IllegalStateException("Unexpected value: " + md4Var);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "Message{text='" + ((String) this.b) + "', attaches=" + ((zy) this.c) + "}";
            default:
                return super.toString();
        }
    }

    public i62() {
        this(new ArrayList(), new ArrayList());
    }

    public i62(List list, List list2) {
        this.b = new ArrayList(list);
        this.c = new ArrayList(list2);
    }
}
