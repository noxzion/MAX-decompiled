package defpackage;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes.dex */
public final class l68 {
    public static final l68 g;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public final String a;
    public final a68 b;
    public final z58 c;
    public final z78 d;
    public final v58 e;
    public final d68 f;

    static {
        r58 r58Var = new r58();
        q44 q44Var = new q44();
        Collections.emptyList();
        e8c e8cVar = e8c.X;
        x58 x58Var = new x58();
        d68 d68Var = d68.d;
        oyb.k(((Uri) q44Var.e) == null || ((UUID) q44Var.d) != null);
        g = new l68("", r58Var.c(), null, x58Var.a(), z78.J, d68Var);
        h = Integer.toString(0, 36);
        i = Integer.toString(1, 36);
        j = Integer.toString(2, 36);
        k = Integer.toString(3, 36);
        l = Integer.toString(4, 36);
        m = Integer.toString(5, 36);
    }

    public l68(String str, v58 v58Var, a68 a68Var, z58 z58Var, z78 z78Var, d68 d68Var) {
        this.a = str;
        this.b = a68Var;
        this.c = z58Var;
        this.d = z78Var;
        this.e = v58Var;
        this.f = d68Var;
    }

    public static l68 b(Bundle bundle) {
        v58 v58Var;
        d68 d68Var;
        Map mapB;
        w58 w58Var;
        p58 p58Var;
        e8c e8cVarJ;
        e8c e8cVarV;
        a68 a68Var;
        boolean z = false;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        z58 z58VarB = bundle2 == null ? z58.f : z58.b(bundle2);
        Bundle bundle3 = bundle.getBundle(j);
        z78 z78VarB = bundle3 == null ? z78.J : z78.b(bundle3);
        Bundle bundle4 = bundle.getBundle(k);
        if (bundle4 == null) {
            v58Var = v58.p;
        } else {
            r58 r58Var = new r58();
            t58 t58Var = t58.h;
            r58Var.e(bundle4.getLong(t58.i, t58Var.a));
            r58Var.d(oze.S(bundle4.getLong(t58.j, t58Var.c)));
            r58Var.c = bundle4.getBoolean(t58.k, t58Var.e);
            r58Var.d = bundle4.getBoolean(t58.l, t58Var.f);
            r58Var.e = bundle4.getBoolean(t58.m, t58Var.g);
            String str = t58.n;
            long j2 = t58Var.b;
            long j3 = bundle4.getLong(str, j2);
            if (j3 != j2) {
                r58Var.f(j3);
            }
            String str2 = t58.o;
            long j4 = t58Var.d;
            long j5 = bundle4.getLong(str2, j4);
            if (j5 != j4) {
                r58Var.d(j5);
            }
            v58Var = new v58(r58Var);
        }
        v58 v58Var2 = v58Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            d68Var = d68.d;
        } else {
            it4 it4Var = new it4();
            it4Var.a = (Uri) bundle5.getParcelable(d68.e);
            it4Var.b = bundle5.getString(d68.f);
            it4Var.c = bundle5.getBundle(d68.g);
            d68Var = new d68(it4Var);
        }
        d68 d68Var2 = d68Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            a68Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(a68.l);
            if (bundle7 == null) {
                w58Var = null;
            } else {
                String string2 = bundle7.getString(w58.i);
                string2.getClass();
                UUID uuidFromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(w58.j);
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(w58.k);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    mapB = j8c.w0;
                } else {
                    HashMap map = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str3 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str3);
                            if (string3 != null) {
                                map.put(str3, string3);
                            }
                        }
                    }
                    mapB = zs6.b(map);
                }
                boolean z2 = bundle7.getBoolean(w58.l, false);
                boolean z3 = bundle7.getBoolean(w58.m, false);
                boolean z4 = bundle7.getBoolean(w58.n, false);
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(w58.o);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                ws6 ws6VarJ = ws6.j(arrayList);
                byte[] byteArray = bundle7.getByteArray(w58.p);
                q44 q44Var = new q44();
                q44Var.d = uuidFromString;
                q44Var.e = uri;
                q44Var.f = zs6.b(mapB);
                q44Var.a = z2;
                q44Var.c = z4;
                q44Var.b = z3;
                q44Var.g = ws6.j(ws6VarJ);
                q44Var.h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                w58Var = new w58(q44Var);
            }
            Bundle bundle10 = bundle6.getBundle(a68.m);
            if (bundle10 == null) {
                p58Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(p58.b);
                uri2.getClass();
                gvf gvfVar = new gvf(19, z);
                gvfVar.b = uri2;
                p58Var = new p58(gvfVar);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(a68.n);
            if (parcelableArrayList == null) {
                po5 po5Var = ws6.b;
                e8cVarJ = e8c.X;
            } else {
                ts6 ts6VarI = ws6.i();
                for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i2);
                    bundle11.getClass();
                    ts6VarI.a(new izd(bundle11.getInt(izd.o, 0), bundle11.getInt(izd.X, 0), bundle11.getInt(izd.Y, 0)));
                }
                e8cVarJ = ts6VarI.j();
            }
            e8c e8cVar = e8cVarJ;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(a68.p);
            if (parcelableArrayList2 == null) {
                po5 po5Var2 = ws6.b;
                e8cVarV = e8c.X;
            } else {
                e8cVarV = gt0.v(new x48(6), parcelableArrayList2);
            }
            e8c e8cVar2 = e8cVarV;
            long j6 = bundle6.getLong(a68.q, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(a68.j);
            uri3.getClass();
            a68Var = new a68(uri3, bundle6.getString(a68.k), w58Var, p58Var, e8cVar, bundle6.getString(a68.o), e8cVar2, null, j6);
        }
        return new l68(string, v58Var2, a68Var, z58VarB, z78VarB, d68Var2);
    }

    public static l68 c(Uri uri) {
        a68 a68Var;
        r58 r58Var = new r58();
        q44 q44Var = new q44();
        List listEmptyList = Collections.emptyList();
        e8c e8cVar = e8c.X;
        x58 x58Var = new x58();
        d68 d68Var = d68.d;
        oyb.k(((Uri) q44Var.e) == null || ((UUID) q44Var.d) != null);
        if (uri != null) {
            a68Var = new a68(uri, null, ((UUID) q44Var.d) != null ? new w58(q44Var) : null, null, listEmptyList, null, e8cVar, null, -9223372036854775807L);
        } else {
            a68Var = null;
        }
        return new l68("", new v58(r58Var), a68Var, new z58(x58Var), z78.J, d68Var);
    }

    public final q58 a() {
        q44 q44Var;
        q58 q58Var = new q58();
        q58Var.d = new r58();
        q58Var.e = new q44();
        q58Var.f = Collections.emptyList();
        q58Var.h = e8c.X;
        q58Var.m = new x58();
        q58Var.n = d68.d;
        q58Var.k = -9223372036854775807L;
        q58Var.d = this.e.a();
        q58Var.a = this.a;
        q58Var.l = this.d;
        q58Var.m = this.c.a();
        q58Var.n = this.f;
        a68 a68Var = this.b;
        if (a68Var != null) {
            q58Var.g = a68Var.f;
            q58Var.c = a68Var.b;
            q58Var.b = a68Var.a;
            q58Var.f = a68Var.e;
            q58Var.h = a68Var.g;
            q58Var.j = a68Var.h;
            w58 w58Var = a68Var.c;
            if (w58Var != null) {
                q44Var = new q44();
                q44Var.d = w58Var.a;
                q44Var.e = w58Var.b;
                q44Var.f = w58Var.c;
                q44Var.a = w58Var.d;
                q44Var.b = w58Var.e;
                q44Var.c = w58Var.f;
                q44Var.g = w58Var.g;
                q44Var.h = w58Var.h;
            } else {
                q44Var = new q44();
            }
            q58Var.e = q44Var;
            q58Var.i = a68Var.d;
            q58Var.k = a68Var.i;
        }
        return q58Var;
    }

    public final Bundle d(boolean z) {
        a68 a68Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        z58 z58Var = z58.f;
        z58 z58Var2 = this.c;
        if (!z58Var2.equals(z58Var)) {
            bundle.putBundle(i, z58Var2.c());
        }
        z78 z78Var = z78.J;
        z78 z78Var2 = this.d;
        if (!z78Var2.equals(z78Var)) {
            bundle.putBundle(j, z78Var2.c());
        }
        t58 t58Var = t58.h;
        v58 v58Var = this.e;
        if (!v58Var.equals(t58Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = t58Var.a;
            long j3 = v58Var.a;
            if (j3 != j2) {
                bundle2.putLong(t58.i, j3);
            }
            long j4 = t58Var.c;
            long j5 = v58Var.c;
            if (j5 != j4) {
                bundle2.putLong(t58.j, j5);
            }
            long j6 = t58Var.b;
            long j7 = v58Var.b;
            if (j7 != j6) {
                bundle2.putLong(t58.n, j7);
            }
            long j8 = t58Var.d;
            long j9 = v58Var.d;
            if (j9 != j8) {
                bundle2.putLong(t58.o, j9);
            }
            boolean z2 = t58Var.e;
            boolean z3 = v58Var.e;
            if (z3 != z2) {
                bundle2.putBoolean(t58.k, z3);
            }
            boolean z4 = t58Var.f;
            boolean z5 = v58Var.f;
            if (z5 != z4) {
                bundle2.putBoolean(t58.l, z5);
            }
            boolean z6 = t58Var.g;
            boolean z7 = v58Var.g;
            if (z7 != z6) {
                bundle2.putBoolean(t58.m, z7);
            }
            bundle.putBundle(k, bundle2);
        }
        d68 d68Var = d68.d;
        d68 d68Var2 = this.f;
        if (!d68Var2.equals(d68Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = d68Var2.a;
            if (uri != null) {
                bundle3.putParcelable(d68.e, uri);
            }
            String str2 = d68Var2.b;
            if (str2 != null) {
                bundle3.putString(d68.f, str2);
            }
            Bundle bundle4 = d68Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(d68.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (a68Var = this.b) != null) {
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(a68.j, a68Var.a);
            String str3 = a68Var.b;
            if (str3 != null) {
                bundle5.putString(a68.k, str3);
            }
            w58 w58Var = a68Var.c;
            if (w58Var != null) {
                Bundle bundle6 = new Bundle();
                bundle6.putString(w58.i, w58Var.a.toString());
                Uri uri2 = w58Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(w58.j, uri2);
                }
                zs6 zs6Var = w58Var.c;
                if (!zs6Var.isEmpty()) {
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : zs6Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(w58.k, bundle7);
                }
                boolean z8 = w58Var.d;
                if (z8) {
                    bundle6.putBoolean(w58.l, z8);
                }
                boolean z9 = w58Var.e;
                if (z9) {
                    bundle6.putBoolean(w58.m, z9);
                }
                boolean z10 = w58Var.f;
                if (z10) {
                    bundle6.putBoolean(w58.n, z10);
                }
                ws6 ws6Var = w58Var.g;
                if (!ws6Var.isEmpty()) {
                    bundle6.putIntegerArrayList(w58.o, new ArrayList<>(ws6Var));
                }
                byte[] bArr = w58Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(w58.p, bArr);
                }
                bundle5.putBundle(a68.l, bundle6);
            }
            p58 p58Var = a68Var.d;
            if (p58Var != null) {
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(p58.b, p58Var.a);
                bundle5.putBundle(a68.m, bundle8);
            }
            List list = a68Var.e;
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(a68.n, gt0.M(list, new x48(4)));
            }
            String str4 = a68Var.f;
            if (str4 != null) {
                bundle5.putString(a68.o, str4);
            }
            ws6 ws6Var2 = a68Var.g;
            if (!ws6Var2.isEmpty()) {
                bundle5.putParcelableArrayList(a68.p, gt0.M(ws6Var2, new x48(5)));
            }
            long j10 = a68Var.i;
            if (j10 != -9223372036854775807L) {
                bundle5.putLong(a68.q, j10);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l68)) {
            return false;
        }
        l68 l68Var = (l68) obj;
        return oze.a(this.a, l68Var.a) && this.e.equals(l68Var.e) && oze.a(this.b, l68Var.b) && oze.a(this.c, l68Var.c) && oze.a(this.d, l68Var.d) && oze.a(this.f, l68Var.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        a68 a68Var = this.b;
        return this.f.hashCode() + ((this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((iHashCode + (a68Var != null ? a68Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
