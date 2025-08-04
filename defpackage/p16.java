package defpackage;

import android.database.Cursor;
import java.util.AbstractSet;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class p16 {
    public static final String[] d = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", "prefix=", "uncompress="};
    public final String a;
    public final Set b;
    public final Set c;

    public p16(String str, AbstractSet abstractSet, Set set) {
        this.a = str;
        this.b = abstractSet;
        this.c = set;
    }

    public static final p16 a(sz5 sz5Var, String str) {
        u3d u3dVar = new u3d();
        Cursor cursorQ0 = sz5Var.q0("PRAGMA table_info(`" + str + "`)");
        try {
            if (cursorQ0.getColumnCount() > 0) {
                int columnIndex = cursorQ0.getColumnIndex("name");
                while (cursorQ0.moveToNext()) {
                    u3dVar.add(cursorQ0.getString(columnIndex));
                }
            }
            urd.l(cursorQ0, null);
            u3d u3dVarH = z3d.h(u3dVar);
            cursorQ0 = sz5Var.q0("SELECT * FROM sqlite_master WHERE `name` = '" + str + '\'');
            try {
                String string = cursorQ0.moveToFirst() ? cursorQ0.getString(cursorQ0.getColumnIndexOrThrow("sql")) : "";
                urd.l(cursorQ0, null);
                return new p16(str, u3dVarH, pfa.z(string));
            } finally {
            }
        } finally {
            try {
                throw th;
            } finally {
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p16)) {
            return false;
        }
        p16 p16Var = (p16) obj;
        if (hhd.f(this.a, p16Var.a) && hhd.f(this.b, p16Var.b)) {
            return hhd.f(this.c, p16Var.c);
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "FtsTableInfo{name='" + this.a + "', columns=" + this.b + ", options=" + this.c + "'}";
    }

    public p16(String str, HashSet hashSet, String str2) {
        this(str, hashSet, pfa.z(str2));
    }
}
