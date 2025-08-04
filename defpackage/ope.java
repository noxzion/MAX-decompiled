package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.opengl.GLES20;
import android.util.Pair;
import android.util.Range;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.compat.CameraAccessExceptionCompat;
import androidx.camera.core.InitializationException;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public class ope implements s3e, m96, jtc, ktc {
    public Object X;
    public final Object Y;
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public Object o;

    public /* synthetic */ ope(Object obj, Object obj2, byte[] bArr, Object[] objArr, int i, int i2) {
        this.a = i2;
        this.o = obj;
        this.X = obj2;
        this.Y = bArr;
        this.c = objArr;
        this.b = i;
    }

    public static void s(String str) {
        if (p0e.M(str, ":memory:", true)) {
            return;
        }
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean z2 = hhd.o(str.charAt(!z ? i : length), 32) <= 0;
            if (z) {
                if (!z2) {
                    break;
                } else {
                    length--;
                }
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        if (str.subSequence(i, length + 1).toString().length() == 0) {
            return;
        }
        try {
            SQLiteDatabase.deleteDatabase(new File(str));
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ void v(ope opeVar, String str, int i, String str2, int i2) {
        if ((i2 & 2) != 0) {
            i = opeVar.b;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        opeVar.u(i, str, str2);
        throw null;
    }

    public int A(int i) {
        if (i < 0) {
            return -1;
        }
        int childCount = ((u41) this.o).a.getChildCount();
        int i2 = i;
        while (i2 < childCount) {
            xw2 xw2Var = (xw2) this.X;
            int iQ = i - (i2 - xw2Var.Q(i2));
            if (iQ == 0) {
                while (xw2Var.S(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iQ;
        }
        return -1;
    }

    public String B(String str) {
        HashMap map = (HashMap) this.X;
        if (!map.containsKey(str)) {
            return null;
        }
        for (String str2 : (List) map.get(str)) {
            Iterator it = ((ArrayList) this.Y).iterator();
            while (it.hasNext()) {
                fu1 fu1VarF = ((fu1) it.next()).f();
                e07.j("CameraInfo doesn't contain Camera2 implementation.", fu1VarF instanceof or1);
                if (str2.equals(((or1) ((or1) fu1VarF).c.b).a)) {
                    return str2;
                }
            }
        }
        return null;
    }

    public View C(int i) {
        return ((u41) this.o).a.getChildAt(i);
    }

    public int D() {
        return ((u41) this.o).a.getChildCount();
    }

    public void E(View view) {
        ((ArrayList) this.Y).add(view);
        u41 u41Var = (u41) this.o;
        u41Var.getClass();
        b7c b7cVarU = RecyclerView.U(view);
        if (b7cVarU != null) {
            int i = b7cVarU.F0;
            View view2 = b7cVarU.a;
            if (i != -1) {
                b7cVarU.E0 = i;
            } else {
                WeakHashMap weakHashMap = eaf.a;
                b7cVarU.E0 = view2.getImportantForAccessibility();
            }
            RecyclerView recyclerView = u41Var.a;
            if (recyclerView.Z()) {
                b7cVarU.F0 = 4;
                recyclerView.J1.add(b7cVarU);
            } else {
                WeakHashMap weakHashMap2 = eaf.a;
                view2.setImportantForAccessibility(4);
            }
        }
    }

    public boolean F(ope opeVar, int i) {
        return opeVar != null && mze.a(((i9c[]) this.o)[i], ((i9c[]) opeVar.o)[i]) && mze.a(((f55[]) this.X)[i], ((f55[]) opeVar.X)[i]);
    }

    public boolean G(ope opeVar, int i) {
        return opeVar != null && oze.a(((j9c[]) this.o)[i], ((j9c[]) opeVar.o)[i]) && oze.a(((g55[]) this.X)[i], ((g55[]) opeVar.X)[i]);
    }

    public boolean H(View view) {
        return ((ArrayList) this.Y).contains(view);
    }

    public boolean I(int i) {
        switch (this.a) {
            case 0:
                if (((i9c[]) this.o)[i] != null) {
                }
                break;
            default:
                if (((j9c[]) this.o)[i] != null) {
                }
                break;
        }
        return false;
    }

    public void J(sz5 sz5Var) {
        Cursor cursorQ0 = sz5Var.q0("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
        try {
            boolean z = false;
            if (cursorQ0.moveToFirst()) {
                if (cursorQ0.getInt(0) == 0) {
                    z = true;
                }
            }
            urd.l(cursorQ0, null);
            rx rxVar = (rx) this.X;
            rxVar.b(sz5Var);
            if (!z) {
                ns8 ns8VarR = rxVar.r(sz5Var);
                if (!ns8VarR.b) {
                    throw new IllegalStateException("Pre-packaged database has an invalid schema: " + ns8VarR.c);
                }
            }
            Y(sz5Var);
            rxVar.n();
        } finally {
        }
    }

    public void K(sz5 sz5Var, int i, int i2) {
        M(sz5Var, i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void L(defpackage.sz5 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'"
            android.database.Cursor r0 = r6.q0(r0)
            boolean r1 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L15
            r2 = 0
            if (r1 == 0) goto L18
            int r1 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L15
            if (r1 == 0) goto L18
            r1 = 1
            goto L19
        L15:
            r5 = move-exception
            goto L8f
        L18:
            r1 = r2
        L19:
            r3 = 0
            defpackage.urd.l(r0, r3)
            java.lang.Object r0 = r5.X
            rx r0 = (defpackage.rx) r0
            if (r1 == 0) goto L68
            ygd r1 = new ygd
            java.lang.String r4 = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"
            r1.<init>(r4)
            android.database.Cursor r1 = r6.o0(r1)
            boolean r4 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L39
            if (r4 == 0) goto L3b
            java.lang.String r2 = r1.getString(r2)     // Catch: java.lang.Throwable -> L39
            goto L3c
        L39:
            r5 = move-exception
            goto L62
        L3b:
            r2 = r3
        L3c:
            defpackage.urd.l(r1, r3)
            java.lang.Object r1 = r5.Y
            java.lang.String r1 = (java.lang.String) r1
            boolean r4 = defpackage.hhd.f(r1, r2)
            if (r4 != 0) goto L73
            java.lang.Object r4 = r5.c
            java.lang.String r4 = (java.lang.String) r4
            boolean r4 = defpackage.hhd.f(r4, r2)
            if (r4 == 0) goto L54
            goto L73
        L54:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "
            java.lang.String r0 = ", found: "
            java.lang.String r6 = defpackage.me4.j(r6, r1, r0, r2)
            r5.<init>(r6)
            throw r5
        L62:
            throw r5     // Catch: java.lang.Throwable -> L63
        L63:
            r6 = move-exception
            defpackage.urd.l(r1, r5)
            throw r6
        L68:
            ns8 r1 = r0.r(r6)
            boolean r2 = r1.b
            if (r2 == 0) goto L79
            r5.Y(r6)
        L73:
            r0.o(r6)
            r5.o = r3
            return
        L79:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r0 = "Pre-packaged database has an invalid schema: "
            r6.<init>(r0)
            java.lang.String r0 = r1.c
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            r5.<init>(r6)
            throw r5
        L8f:
            throw r5     // Catch: java.lang.Throwable -> L90
        L90:
            r6 = move-exception
            defpackage.urd.l(r0, r5)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ope.L(sz5):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0041 A[EDGE_INSN: B:61:0x0041->B:18:0x0041 BREAK  A[LOOP:1: B:12:0x0029->B:64:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void M(defpackage.sz5 r17, int r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            java.lang.Object r4 = r0.o
            b04 r4 = (defpackage.b04) r4
            java.lang.Object r5 = r0.X
            rx r5 = (defpackage.rx) r5
            if (r4 == 0) goto Lc0
            mv4 r4 = r4.d
            r4.getClass()
            if (r2 != r3) goto L1d
            hw4 r4 = defpackage.hw4.a
            goto L85
        L1d:
            r7 = 0
            if (r3 <= r2) goto L22
            r8 = 1
            goto L23
        L22:
            r8 = r7
        L23:
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            r10 = r2
        L29:
            if (r8 == 0) goto L2e
            if (r10 >= r3) goto L84
            goto L30
        L2e:
            if (r10 <= r3) goto L84
        L30:
            java.lang.Object r11 = r4.b
            java.util.LinkedHashMap r11 = (java.util.LinkedHashMap) r11
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            java.lang.Object r11 = r11.get(r12)
            java.util.TreeMap r11 = (java.util.TreeMap) r11
            r12 = 0
            if (r11 != 0) goto L43
        L41:
            r4 = r12
            goto L85
        L43:
            if (r8 == 0) goto L4a
            java.util.NavigableSet r13 = r11.descendingKeySet()
            goto L4e
        L4a:
            java.util.Set r13 = r11.keySet()
        L4e:
            java.util.Iterator r13 = r13.iterator()
        L52:
            boolean r14 = r13.hasNext()
            if (r14 == 0) goto L80
            java.lang.Object r14 = r13.next()
            java.lang.Integer r14 = (java.lang.Integer) r14
            if (r8 == 0) goto L6b
            int r15 = r10 + 1
            int r6 = r14.intValue()
            if (r15 > r6) goto L52
            if (r6 > r3) goto L52
            goto L73
        L6b:
            int r6 = r14.intValue()
            if (r3 > r6) goto L52
            if (r6 >= r10) goto L52
        L73:
            java.lang.Object r6 = r11.get(r14)
            r9.add(r6)
            int r10 = r14.intValue()
            r6 = 1
            goto L81
        L80:
            r6 = r7
        L81:
            if (r6 != 0) goto L29
            goto L41
        L84:
            r4 = r9
        L85:
            if (r4 == 0) goto Lc0
            r5.p(r1)
            java.util.Iterator r2 = r4.iterator()
        L8e:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L9e
            java.lang.Object r3 = r2.next()
            x39 r3 = (defpackage.x39) r3
            r3.a(r1)
            goto L8e
        L9e:
            ns8 r2 = r5.r(r1)
            boolean r3 = r2.b
            if (r3 == 0) goto Laa
            r16.Y(r17)
            goto Ld2
        Laa:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "Migration didn't properly handle: "
            r1.<init>(r3)
            java.lang.String r2 = r2.c
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lc0:
            java.lang.Object r0 = r0.o
            b04 r0 = (defpackage.b04) r0
            if (r0 == 0) goto Ld3
            boolean r0 = r0.a(r2, r3)
            if (r0 != 0) goto Ld3
            r5.c(r1)
            r5.b(r1)
        Ld2:
            return
        Ld3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "A migration from "
            java.lang.String r4 = " to "
            java.lang.String r5 = " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."
            java.lang.String r1 = defpackage.rf0.g(r1, r2, r4, r3, r5)
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ope.M(sz5, int, int):void");
    }

    public byte N() {
        int i = this.b;
        while (true) {
            int iP = P(i);
            if (iP == -1) {
                this.b = iP;
                return (byte) 10;
            }
            char cCharAt = ((String) this.c).charAt(iP);
            if (cCharAt != '\t' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != ' ') {
                this.b = iP;
                return xie.j(cCharAt);
            }
            i = iP + 1;
        }
    }

    public String O(boolean z) {
        String strO;
        byte bN = N();
        if (z) {
            if (bN != 1 && bN != 0) {
                return null;
            }
            strO = q();
        } else {
            if (bN != 1) {
                return null;
            }
            strO = o();
        }
        this.X = strO;
        return strO;
    }

    public int P(int i) {
        if (i < ((String) this.c).length()) {
            return i;
        }
        return -1;
    }

    public synchronized void Q(final p96 p96Var, final long j) {
        try {
            if (this.b > 0) {
                ((ew0) this.Y).v(new i4f() { // from class: qy5
                    @Override // defpackage.i4f
                    public final void run() {
                        ope opeVar = this.a;
                        ((o96) opeVar.X).a((h96) opeVar.o, p96Var, j);
                    }
                });
                this.b--;
            } else {
                ((ArrayDeque) this.c).add(Pair.create(p96Var, Long.valueOf(j)));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void R(int i) {
        u41 u41Var = (u41) this.o;
        int i2 = this.b;
        if (i2 == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i2 == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            int iA = A(i);
            View childAt = u41Var.a.getChildAt(iA);
            if (childAt == null) {
                this.b = 0;
                this.c = null;
                return;
            }
            this.b = 1;
            this.c = childAt;
            if (((xw2) this.X).Z(iA)) {
                X(childAt);
            }
            u41Var.a(iA);
            this.b = 0;
            this.c = null;
        } catch (Throwable th) {
            this.b = 0;
            this.c = null;
            throw th;
        }
    }

    public synchronized void S() {
        try {
            if (((ArrayDeque) this.c).isEmpty()) {
                ew0 ew0Var = (ew0) this.Y;
                o96 o96Var = (o96) this.X;
                Objects.requireNonNull(o96Var);
                ew0Var.v(new ny1(o96Var, 1));
            } else {
                ((ArrayDeque) this.c).add(Pair.create(p96.e, Long.MIN_VALUE));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public int T() {
        char cCharAt;
        int i = this.b;
        if (i == -1) {
            return i;
        }
        while (true) {
            String str = (String) this.c;
            if (i >= str.length() || !((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i++;
        }
        this.b = i;
        return i;
    }

    public boolean U() {
        int iT = T();
        String str = (String) this.c;
        if (iT >= str.length() || iT == -1 || str.charAt(iT) != ',') {
            return false;
        }
        this.b++;
        return true;
    }

    public boolean V(boolean z) {
        int iP = P(T());
        String str = (String) this.c;
        int length = str.length() - iP;
        if (length < 4 || iP == -1) {
            return false;
        }
        for (int i = 0; i < 4; i++) {
            if ("null".charAt(i) != str.charAt(iP + i)) {
                return false;
            }
        }
        if (length > 4 && xie.j(str.charAt(iP + 4)) == 0) {
            return false;
        }
        if (!z) {
            return true;
        }
        this.b = iP + 4;
        return true;
    }

    public void W(char c) {
        int i = this.b;
        if (i > 0 && c == '\"') {
            try {
                this.b = i - 1;
                String strQ = q();
                this.b = i;
                if (hhd.f(strQ, "null")) {
                    u(this.b - 1, "Expected string literal but 'null' literal was found", "Use 'coerceInputValues = true' in 'Json {}' builder to coerce nulls if property has a default value.");
                    throw null;
                }
            } catch (Throwable th) {
                this.b = i;
                throw th;
            }
        }
        w(xie.j(c), true);
        throw null;
    }

    public void X(View view) {
        if (((ArrayList) this.Y).remove(view)) {
            u41 u41Var = (u41) this.o;
            u41Var.getClass();
            b7c b7cVarU = RecyclerView.U(view);
            if (b7cVarU != null) {
                int i = b7cVarU.E0;
                RecyclerView recyclerView = u41Var.a;
                if (recyclerView.Z()) {
                    b7cVarU.F0 = i;
                    recyclerView.J1.add(b7cVarU);
                } else {
                    WeakHashMap weakHashMap = eaf.a;
                    b7cVarU.a.setImportantForAccessibility(i);
                }
                b7cVarU.E0 = 0;
            }
        }
    }

    public void Y(sz5 sz5Var) {
        sz5Var.U("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        sz5Var.U("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + ((String) this.Y) + "')");
    }

    public void Z(int i) {
        int[] iArr = (int[]) this.Y;
        if (iArr[i] != 0) {
            return;
        }
        iArr[i] = 1;
        for (vb6 vb6Var : ((vb6[][]) this.X)[i]) {
            Z(vb6Var.a.b);
            int i2 = this.b;
            this.b = i2 - 1;
            ((vb6[]) this.o)[i2] = vb6Var;
        }
        iArr[i] = 2;
    }

    public void a(int i, View view, boolean z) {
        u41 u41Var = (u41) this.o;
        int childCount = i < 0 ? u41Var.a.getChildCount() : A(i);
        ((xw2) this.X).W(childCount, z);
        if (z) {
            E(view);
        }
        RecyclerView recyclerView = u41Var.a;
        recyclerView.addView(view, childCount);
        b7c b7cVarU = RecyclerView.U(view);
        f6c f6cVar = recyclerView.E0;
        if (f6cVar != null && b7cVarU != null) {
            f6cVar.w(b7cVarU);
        }
        ArrayList arrayList = recyclerView.U0;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                ((o6c) recyclerView.U0.get(size)).d(view);
            }
        }
    }

    @Override // defpackage.jtc
    public void b(bke bkeVar, h75 h75Var, pse pseVar) {
    }

    public int c(int i, CharSequence charSequence) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            ((StringBuilder) this.Y).append((char) (x(i + 3, charSequence) + (x(i, charSequence) << 12) + (x(i + 1, charSequence) << 8) + (x(i + 2, charSequence) << 4)));
            return i2;
        }
        this.b = i;
        if (i2 < charSequence.length()) {
            return c(this.b, charSequence);
        }
        v(this, "Unexpected EOF during unicode escape", 0, null, 6);
        throw null;
    }

    public void d(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        u41 u41Var = (u41) this.o;
        int childCount = i < 0 ? u41Var.a.getChildCount() : A(i);
        ((xw2) this.X).W(childCount, z);
        if (z) {
            E(view);
        }
        u41Var.getClass();
        b7c b7cVarU = RecyclerView.U(view);
        RecyclerView recyclerView = u41Var.a;
        if (b7cVarU != null) {
            if (!b7cVarU.r() && !b7cVarU.w()) {
                StringBuilder sb = new StringBuilder("Called attach on a child which is not detached: ");
                sb.append(b7cVarU);
                throw new IllegalArgumentException(th2.g(recyclerView, sb));
            }
            if (RecyclerView.Q1) {
                b7cVarU.toString();
            }
            b7cVarU.y0 &= -257;
        } else if (RecyclerView.P1) {
            StringBuilder sb2 = new StringBuilder("No ViewHolder found for child: ");
            sb2.append(view);
            sb2.append(", index: ");
            sb2.append(childCount);
            throw new IllegalArgumentException(th2.g(recyclerView, sb2));
        }
        recyclerView.attachViewToParent(view, childCount, layoutParams);
    }

    @Override // defpackage.ktc
    public void e(cke ckeVar, i75 i75Var, pse pseVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0139  */
    @Override // defpackage.ktc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(defpackage.ija r36) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ope.f(ija):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x012e  */
    @Override // defpackage.jtc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void g(defpackage.yze r28) {
        /*
            Method dump skipped, instructions count: 695
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ope.g(yze):void");
    }

    @Override // defpackage.s3e
    public Object get() {
        Range range = ((n80) this.X).a;
        m80 m80Var = (m80) this.Y;
        int iL = gwf.L(156000, m80Var.c, 2, m80Var.b, 48000, range);
        oz2 oz2Var = new oz2();
        oz2Var.b = -1;
        String str = (String) this.o;
        if (str == null) {
            throw new NullPointerException("Null mimeType");
        }
        oz2Var.a = str;
        oz2Var.b = Integer.valueOf(this.b);
        kje kjeVar = (kje) this.c;
        if (kjeVar == null) {
            throw new NullPointerException("Null inputTimebase");
        }
        oz2Var.c = kjeVar;
        oz2Var.f = Integer.valueOf(m80Var.c);
        oz2Var.e = Integer.valueOf(m80Var.b);
        oz2Var.d = Integer.valueOf(iL);
        return oz2Var.e();
    }

    public boolean h() {
        int i = this.b;
        if (i == -1) {
            return false;
        }
        while (true) {
            String str = (String) this.c;
            if (i >= str.length()) {
                this.b = i;
                return false;
            }
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i;
                return (cCharAt == ',' || cCharAt == ':' || cCharAt == ']' || cCharAt == '}') ? false : true;
            }
            i++;
        }
    }

    @Override // defpackage.m96
    public synchronized void i() {
        Pair pair = (Pair) ((ArrayDeque) this.c).poll();
        if (pair == null) {
            this.b++;
            return;
        }
        ((ew0) this.Y).v(new my1(this, 3, pair));
        Pair pair2 = (Pair) ((ArrayDeque) this.c).peek();
        if (pair2 != null && ((Long) pair2.second).longValue() == Long.MIN_VALUE) {
            ew0 ew0Var = (ew0) this.Y;
            o96 o96Var = (o96) this.X;
            Objects.requireNonNull(o96Var);
            ew0Var.v(new ny1(o96Var, 1));
            ((ArrayDeque) this.c).remove();
        }
    }

    public void j(int i, String str) {
        String str2 = (String) this.c;
        if (str2.length() - i < str.length()) {
            v(this, "Unexpected end of boolean literal", 0, null, 6);
            throw null;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (str2.charAt(i + i2) | ' ')) {
                v(this, "Expected valid boolean literal prefix, but had '" + q() + '\'', 0, null, 6);
                throw null;
            }
        }
        this.b = str.length() + i;
    }

    public String l() {
        String string;
        n('\"');
        int i = this.b;
        String str = (String) this.c;
        int iZ = h0e.Z(str, '\"', i, false, 4);
        if (iZ == -1) {
            q();
            w((byte) 1, false);
            throw null;
        }
        int i2 = i;
        while (i2 < iZ) {
            if (str.charAt(i2) == '\\') {
                int iP = this.b;
                char cCharAt = str.charAt(i2);
                boolean z = false;
                while (cCharAt != '\"') {
                    if (cCharAt == '\\') {
                        ((StringBuilder) this.Y).append((CharSequence) str, iP, i2);
                        int iP2 = P(i2 + 1);
                        if (iP2 == -1) {
                            v(this, "Expected escape sequence to continue, got EOF", 0, null, 6);
                            throw null;
                        }
                        int iC = iP2 + 1;
                        char cCharAt2 = str.charAt(iP2);
                        if (cCharAt2 == 'u') {
                            iC = c(iC, str);
                        } else {
                            char c = cCharAt2 < 'u' ? v12.a[cCharAt2] : (char) 0;
                            if (c == 0) {
                                v(this, "Invalid escaped char '" + cCharAt2 + '\'', 0, null, 6);
                                throw null;
                            }
                            ((StringBuilder) this.Y).append(c);
                        }
                        iP = P(iC);
                        if (iP == -1) {
                            v(this, "Unexpected EOF", iP, null, 4);
                            throw null;
                        }
                    } else {
                        i2++;
                        if (i2 >= str.length()) {
                            ((StringBuilder) this.Y).append((CharSequence) str, iP, i2);
                            iP = P(i2);
                            if (iP == -1) {
                                v(this, "Unexpected EOF", iP, null, 4);
                                throw null;
                            }
                        } else {
                            continue;
                            cCharAt = str.charAt(i2);
                        }
                    }
                    i2 = iP;
                    z = true;
                    cCharAt = str.charAt(i2);
                }
                if (z) {
                    ((StringBuilder) this.Y).append((CharSequence) str, iP, i2);
                    StringBuilder sb = (StringBuilder) this.Y;
                    String string2 = sb.toString();
                    sb.setLength(0);
                    string = string2;
                } else {
                    string = str.subSequence(iP, i2).toString();
                }
                this.b = i2 + 1;
                return string;
            }
            i2++;
        }
        this.b = iZ + 1;
        return str.substring(i, iZ);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002f, code lost:
    
        r4.b = r3.length();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0035, code lost:
    
        return 10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte m() {
        /*
            r4 = this;
            int r0 = r4.b
        L2:
            r1 = -1
            r2 = 10
            java.lang.Object r3 = r4.c
            java.lang.String r3 = (java.lang.String) r3
            if (r0 == r1) goto L2f
            int r1 = r3.length()
            if (r0 >= r1) goto L2f
            int r1 = r0 + 1
            char r0 = r3.charAt(r0)
            r3 = 32
            if (r0 == r3) goto L2d
            if (r0 == r2) goto L2d
            r2 = 13
            if (r0 == r2) goto L2d
            r2 = 9
            if (r0 != r2) goto L26
            goto L2d
        L26:
            r4.b = r1
            byte r4 = defpackage.xie.j(r0)
            return r4
        L2d:
            r0 = r1
            goto L2
        L2f:
            int r0 = r3.length()
            r4.b = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ope.m():byte");
    }

    public void n(char c) {
        int i = this.b;
        if (i == -1) {
            W(c);
            throw null;
        }
        while (true) {
            String str = (String) this.c;
            if (i >= str.length()) {
                this.b = -1;
                W(c);
                throw null;
            }
            int i2 = i + 1;
            char cCharAt = str.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.b = i2;
                if (cCharAt == c) {
                    return;
                }
                W(c);
                throw null;
            }
            i = i2;
        }
    }

    public String o() {
        String str = (String) this.X;
        if (str == null) {
            return l();
        }
        this.X = null;
        return str;
    }

    @Override // defpackage.m96
    public synchronized void p() {
        this.b = 0;
        ((ArrayDeque) this.c).clear();
    }

    public String q() {
        String string;
        String str = (String) this.X;
        if (str != null) {
            this.X = null;
            return str;
        }
        int iT = T();
        String str2 = (String) this.c;
        if (iT >= str2.length() || iT == -1) {
            v(this, "EOF", iT, null, 4);
            throw null;
        }
        byte bJ = xie.j(str2.charAt(iT));
        if (bJ == 1) {
            return o();
        }
        if (bJ != 0) {
            v(this, "Expected beginning of the string, but got " + str2.charAt(iT), 0, null, 6);
            throw null;
        }
        boolean z = false;
        while (xie.j(str2.charAt(iT)) == 0) {
            iT++;
            if (iT >= str2.length()) {
                ((StringBuilder) this.Y).append((CharSequence) str2, this.b, iT);
                int iP = P(iT);
                if (iP == -1) {
                    this.b = iT;
                    ((StringBuilder) this.Y).append((CharSequence) str2, 0, 0);
                    StringBuilder sb = (StringBuilder) this.Y;
                    String string2 = sb.toString();
                    sb.setLength(0);
                    return string2;
                }
                iT = iP;
                z = true;
            }
        }
        if (z) {
            ((StringBuilder) this.Y).append((CharSequence) str2, this.b, iT);
            StringBuilder sb2 = (StringBuilder) this.Y;
            String string3 = sb2.toString();
            sb2.setLength(0);
            string = string3;
        } else {
            string = str2.subSequence(this.b, iT).toString();
        }
        this.b = iT;
        return string;
    }

    public String r() {
        String strQ = q();
        if (hhd.f(strQ, "null")) {
            if (((String) this.c).charAt(this.b - 1) != '\"') {
                v(this, "Unexpected 'null' value instead of string literal", 0, null, 6);
                throw null;
            }
        }
        return strQ;
    }

    public void t(int i) {
        int iA = A(i);
        ((xw2) this.X).Z(iA);
        RecyclerView recyclerView = ((u41) this.o).a;
        View childAt = recyclerView.getChildAt(iA);
        if (childAt != null) {
            b7c b7cVarU = RecyclerView.U(childAt);
            if (b7cVarU != null) {
                if (b7cVarU.r() && !b7cVarU.w()) {
                    StringBuilder sb = new StringBuilder("called detach on an already detached child ");
                    sb.append(b7cVarU);
                    throw new IllegalArgumentException(th2.g(recyclerView, sb));
                }
                if (RecyclerView.Q1) {
                    b7cVarU.toString();
                }
                b7cVarU.f(256);
            }
        } else if (RecyclerView.P1) {
            StringBuilder sb2 = new StringBuilder("No view at offset ");
            sb2.append(iA);
            throw new IllegalArgumentException(th2.g(recyclerView, sb2));
        }
        recyclerView.detachViewFromParent(iA);
    }

    public String toString() {
        switch (this.a) {
            case 4:
                return ((xw2) this.X).toString() + ", hidden list:" + ((ArrayList) this.Y).size();
            case 10:
                StringBuilder sb = new StringBuilder("JsonReader(source='");
                sb.append(this.c);
                sb.append("', currentPosition=");
                return hr1.h(sb, this.b, ')');
            default:
                return super.toString();
        }
    }

    public void u(int i, String str, String str2) {
        String strConcat = str2.length() == 0 ? "" : "\n".concat(str2);
        StringBuilder sbN = me4.n(str, " at path: ");
        sbN.append(((jn) this.o).u());
        sbN.append(strConcat);
        throw gp0.b(sbN.toString(), (String) this.c, i);
    }

    public void w(byte b, boolean z) {
        String strJ = xie.J(b);
        int i = z ? this.b - 1 : this.b;
        int i2 = this.b;
        String str = (String) this.c;
        v(this, c3d.i("Expected ", strJ, ", but had '", (i2 == str.length() || i < 0) ? "EOF" : String.valueOf(str.charAt(i)), "' instead"), i, null, 4);
        throw null;
    }

    public int x(int i, CharSequence charSequence) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        v(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6);
        throw null;
    }

    public View y(int i) {
        return ((u41) this.o).a.getChildAt(A(i));
    }

    public int z() {
        return ((u41) this.o).a.getChildCount() - ((ArrayList) this.Y).size();
    }

    public ope(w2d w2dVar, int i, List list, nu7 nu7Var, List list2) {
        this.a = 9;
        this.o = w2dVar;
        this.b = i;
        this.X = list;
        this.Y = nu7Var;
        this.c = list2;
    }

    public ope(b04 b04Var, rx rxVar, String str, String str2) {
        this.a = 8;
        int i = rxVar.b;
        this.a = 8;
        this.b = i;
        this.o = b04Var;
        this.X = rxVar;
        this.Y = str;
        this.c = str2;
    }

    public ope(h96 h96Var, o96 o96Var, ew0 ew0Var) {
        this.a = 5;
        this.o = h96Var;
        this.X = o96Var;
        this.Y = ew0Var;
        this.c = new ArrayDeque();
    }

    public ope(ku1 ku1Var) {
        this.a = 3;
        this.b = 0;
        this.X = new HashMap();
        this.c = new HashSet();
        this.o = new ArrayList();
        this.Y = new ArrayList();
        Set hashSet = new HashSet();
        try {
            hashSet = ku1Var.a.G();
        } catch (CameraAccessExceptionCompat unused) {
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            ArrayList arrayList = new ArrayList((Set) it.next());
            if (arrayList.size() >= 2) {
                String str = (String) arrayList.get(0);
                String str2 = (String) arrayList.get(1);
                try {
                    if (js.x(ku1Var, str) && js.x(ku1Var, str2)) {
                        ((HashSet) this.c).add(new HashSet(Arrays.asList(str, str2)));
                        HashMap map = (HashMap) this.X;
                        if (!map.containsKey(str)) {
                            map.put(str, new ArrayList());
                        }
                        if (!map.containsKey(str2)) {
                            map.put(str2, new ArrayList());
                        }
                        ((List) map.get(str)).add((String) arrayList.get(1));
                        ((List) map.get(str2)).add((String) arrayList.get(0));
                    }
                } catch (InitializationException unused2) {
                }
            }
        }
    }

    public ope(String str, int i, n80 n80Var, m80 m80Var) {
        this.a = 2;
        kje kjeVar = kje.a;
        this.o = str;
        this.b = i;
        this.c = kjeVar;
        this.X = n80Var;
        this.Y = m80Var;
    }

    public ope(u41 u41Var) {
        this.a = 4;
        this.b = 0;
        this.o = u41Var;
        this.X = new xw2(0);
        this.Y = new ArrayList();
    }

    public ope(i9c[] i9cVarArr, f55[] f55VarArr, upe upeVar, bu7 bu7Var) {
        this.a = 0;
        this.o = i9cVarArr;
        this.X = (f55[]) f55VarArr.clone();
        this.Y = upeVar;
        this.c = bu7Var;
        this.b = i9cVarArr.length;
    }

    public ope(j9c[] j9cVarArr, g55[] g55VarArr, spe speVar, cu7 cu7Var) {
        this.a = 1;
        oyb.d(j9cVarArr.length == g55VarArr.length);
        this.o = j9cVarArr;
        this.X = (g55[]) g55VarArr.clone();
        this.Y = speVar;
        this.c = cu7Var;
        this.b = j9cVarArr.length;
    }

    public ope() {
        byte[] bArr;
        byte[] bArr2;
        this.a = 6;
        int iGlCreateProgram = GLES20.glCreateProgram();
        this.b = iGlCreateProgram;
        ete.k();
        ete.a(iGlCreateProgram, 35633, "uniform mat4 uMvpMatrix;\nuniform mat3 uTexMatrix;\nattribute vec4 aPosition;\nattribute vec2 aTexCoords;\nvarying vec2 vTexCoords;\n// Standard transformation.\nvoid main() {\n  gl_Position = uMvpMatrix * aPosition;\n  vTexCoords = (uTexMatrix * vec3(aTexCoords, 1)).xy;\n}\n");
        ete.a(iGlCreateProgram, 35632, "// This is required since the texture data is GL_TEXTURE_EXTERNAL_OES.\n#extension GL_OES_EGL_image_external : require\nprecision mediump float;\n// Standard texture rendering shader.\nuniform samplerExternalOES uTexture;\nvarying vec2 vTexCoords;\nvoid main() {\n  gl_FragColor = texture2D(uTexture, vTexCoords);\n}\n");
        GLES20.glLinkProgram(iGlCreateProgram);
        int i = 0;
        int[] iArr = {0};
        GLES20.glGetProgramiv(iGlCreateProgram, 35714, iArr, 0);
        int i2 = 1;
        if (iArr[0] != 1) {
            String strValueOf = String.valueOf(GLES20.glGetProgramInfoLog(iGlCreateProgram));
            if (strValueOf.length() != 0) {
                "Unable to link shader program: \n".concat(strValueOf);
            }
        }
        GLES20.glUseProgram(iGlCreateProgram);
        this.Y = new HashMap();
        int[] iArr2 = new int[1];
        GLES20.glGetProgramiv(iGlCreateProgram, 35721, iArr2, 0);
        this.o = new gk9[iArr2[0]];
        int i3 = 0;
        while (i3 < iArr2[0]) {
            int i4 = this.b;
            int[] iArr3 = new int[i2];
            GLES20.glGetProgramiv(i4, 35722, iArr3, 0);
            int i5 = iArr3[0];
            byte[] bArr3 = new byte[i5];
            GLES20.glGetActiveAttrib(i4, i3, i5, new int[i2], 0, new int[i2], 0, new int[i2], 0, bArr3, 0);
            int i6 = 0;
            while (true) {
                if (i6 >= i5) {
                    bArr2 = bArr3;
                    i6 = i5;
                    break;
                } else {
                    bArr2 = bArr3;
                    if (bArr2[i6] == 0) {
                        break;
                    }
                    i6++;
                    bArr3 = bArr2;
                }
            }
            String str = new String(bArr2, 0, i6);
            GLES20.glGetAttribLocation(i4, str);
            gk9 gk9Var = new gk9(11);
            ((gk9[]) this.o)[i3] = gk9Var;
            ((HashMap) this.Y).put(str, gk9Var);
            i3++;
            i2 = 1;
        }
        this.c = new HashMap();
        int[] iArr4 = new int[1];
        GLES20.glGetProgramiv(this.b, 35718, iArr4, 0);
        this.X = new hk9[iArr4[0]];
        for (int i7 = 0; i7 < iArr4[i]; i7++) {
            int i8 = this.b;
            int[] iArr5 = new int[1];
            GLES20.glGetProgramiv(i8, 35719, iArr5, i);
            int i9 = iArr5[i];
            byte[] bArr4 = new byte[i9];
            GLES20.glGetActiveUniform(i8, i7, i9, new int[1], 0, new int[1], 0, new int[1], 0, bArr4, 0);
            int i10 = 0;
            while (true) {
                if (i10 >= i9) {
                    bArr = bArr4;
                    i10 = i9;
                    break;
                } else {
                    bArr = bArr4;
                    if (bArr[i10] == 0) {
                        break;
                    }
                    i10++;
                    bArr4 = bArr;
                }
            }
            i = 0;
            String str2 = new String(bArr, 0, i10);
            GLES20.glGetUniformLocation(i8, str2);
            hk9 hk9Var = new hk9(11);
            ((hk9[]) this.X)[i7] = hk9Var;
            ((HashMap) this.c).put(str2, hk9Var);
        }
        ete.k();
    }

    public ope(String str) {
        this.a = 10;
        jn jnVar = new jn((char) 0, 13);
        jnVar.c = new Object[8];
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        jnVar.o = iArr;
        jnVar.b = -1;
        this.o = jnVar;
        this.Y = new StringBuilder();
        this.c = str;
    }

    public ope(lse lseVar, int i) {
        this.a = 11;
        this.c = lseVar;
        this.o = new wx1(new byte[5], 5, 1, (byte) 0);
        this.X = new SparseArray();
        this.Y = new SparseIntArray();
        this.b = i;
    }

    public ope(mse mseVar, int i) {
        this.a = 12;
        this.c = mseVar;
        this.o = new wx1(new byte[5], 5, 2, (byte) 0);
        this.X = new SparseArray();
        this.Y = new SparseIntArray();
        this.b = i;
    }

    public ope(xb6 xb6Var, vb6[] vb6VarArr) {
        this.a = 7;
        this.c = xb6Var;
        int length = vb6VarArr.length;
        this.o = new vb6[length];
        this.b = length - 1;
        int iF = xb6Var.f() + 1;
        vb6[][] vb6VarArr2 = new vb6[iF][];
        int[] iArr = new int[iF];
        for (vb6 vb6Var : vb6VarArr) {
            int i = vb6Var.a.a;
            iArr[i] = iArr[i] + 1;
        }
        for (int i2 = 0; i2 < iF; i2++) {
            vb6VarArr2[i2] = new vb6[iArr[i2]];
        }
        Arrays.fill(iArr, 0);
        for (vb6 vb6Var2 : vb6VarArr) {
            int i3 = vb6Var2.a.a;
            vb6[] vb6VarArr3 = vb6VarArr2[i3];
            int i4 = iArr[i3];
            iArr[i3] = i4 + 1;
            vb6VarArr3[i4] = vb6Var2;
        }
        this.X = vb6VarArr2;
        this.Y = new int[((xb6) this.c).f() + 1];
    }
}
