package defpackage;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ku6 extends l5e implements i26 {
    public final /* synthetic */ bv6 A0;
    public final /* synthetic */ int B0;
    public final /* synthetic */ int C0;
    public final /* synthetic */ boolean D0;
    public ArrayList X;
    public ArrayList Y;
    public ArrayList Z;
    public int w0;
    public /* synthetic */ Object x0;
    public final /* synthetic */ n46 y0;
    public final /* synthetic */ dde z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku6(n46 n46Var, dde ddeVar, bv6 bv6Var, int i, int i2, boolean z, Continuation continuation) {
        super(2, continuation);
        this.y0 = n46Var;
        this.z0 = ddeVar;
        this.A0 = bv6Var;
        this.B0 = i;
        this.C0 = i2;
        this.D0 = z;
    }

    public static final void r(ou3 ou3Var, bv6 bv6Var, dde ddeVar, boolean z) {
        qod qodVar;
        lp.m(ou3Var.getCoroutineContext());
        if (z && (qodVar = bv6Var.G0) != null && qodVar.isActive()) {
            throw new o83("content change", 3);
        }
    }

    public static final boolean s(ou3 ou3Var, bv6 bv6Var, dde ddeVar, boolean z) {
        qod qodVar;
        r(ou3Var, bv6Var, ddeVar, z);
        return z ? n1g.A(ou3Var) && ((qodVar = bv6Var.G0) == null || !qodVar.isActive()) : n1g.A(ou3Var);
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ku6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ku6 ku6Var = new ku6(this.y0, this.z0, this.A0, this.B0, this.C0, this.D0, continuation);
        ku6Var.x0 = obj;
        return ku6Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean z;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ou3 ou3Var;
        pu3 pu3Var = pu3.a;
        int i = this.w0;
        boolean z2 = this.D0;
        final bv6 bv6Var = this.A0;
        dde ddeVar = this.z0;
        if (i == 0) {
            wx3.H(obj);
            final ou3 ou3Var2 = (ou3) this.x0;
            ArrayList arrayList4 = new ArrayList();
            ArrayList arrayList5 = new ArrayList();
            n46 n46Var = this.y0;
            for (final h46 h46Var : n46Var.d()) {
                ContentResolver contentResolver = bv6Var.o;
                final boolean z3 = this.D0;
                final dde ddeVar2 = this.z0;
                pu3 pu3Var2 = pu3Var;
                final ArrayList arrayList6 = arrayList4;
                final ArrayList arrayList7 = arrayList5;
                boolean z4 = z2;
                n46 n46Var2 = n46Var;
                ArrayList arrayList8 = arrayList5;
                ArrayList arrayList9 = arrayList4;
                u16 u16Var = new u16() { // from class: fu6
                    /* JADX WARN: Removed duplicated region for block: B:20:0x004f  */
                    @Override // defpackage.u16
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public final java.lang.Object invoke(java.lang.Object r25) {
                        /*
                            Method dump skipped, instructions count: 308
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu6.invoke(java.lang.Object):java.lang.Object");
                    }
                };
                Uri uriI = h46Var.i();
                String strE = n46Var2.e(h46Var);
                String[] strArrA = n46Var2.a(h46Var);
                String strG = hr1.g(h46Var.d(), " DESC");
                Bundle bundle = new Bundle();
                int i2 = this.B0;
                if (i2 != -1) {
                    bundle.putInt("android:query-arg-limit", i2);
                }
                int i3 = this.C0;
                if (i3 != -1) {
                    bundle.putInt("android:query-arg-offset", i3);
                }
                if (strG != null) {
                    bundle.putStringArray("android:query-arg-sort-columns", new String[]{strG});
                }
                if (strE != null) {
                    bundle.putString("android:query-arg-sql-selection", strE);
                }
                if (strArrA != null) {
                    bundle.putStringArray("android:query-arg-sql-selection-args", strArrA);
                }
                Cursor cursorQuery = contentResolver.query(uriI, h46Var.d, bundle, null);
                if (cursorQuery != null) {
                    try {
                        u16Var.invoke(cursorQuery);
                        urd.l(cursorQuery, null);
                    } finally {
                    }
                }
                n46Var = n46Var2;
                pu3Var = pu3Var2;
                z2 = z4;
                arrayList5 = arrayList8;
                arrayList4 = arrayList9;
            }
            pu3 pu3Var3 = pu3Var;
            boolean z5 = z2;
            ArrayList arrayList10 = arrayList5;
            ArrayList arrayList11 = arrayList4;
            if (!arrayList10.isEmpty() || !arrayList11.isEmpty()) {
                z = z5;
                if (s(ou3Var2, bv6Var, ddeVar, z)) {
                    arrayList10.size();
                    arrayList11.size();
                    arrayList = new ArrayList(arrayList11.size() + arrayList10.size());
                    arrayList2 = arrayList10;
                    arrayList.addAll(arrayList2);
                    arrayList3 = arrayList11;
                    arrayList.addAll(arrayList3);
                    qod qodVarE = xs7.E(ou3Var2, ((n3a) bv6Var.c).b(), null, new hu6(arrayList, null), 2);
                    pae paeVar = bv6Var.c;
                    g37[] g37VarArr = {qodVarE, xs7.E(ou3Var2, ((n3a) paeVar).b(), null, new iu6(arrayList2, null), 2), xs7.E(ou3Var2, ((n3a) paeVar).b(), null, new ju6(arrayList3, null), 2)};
                    this.x0 = ou3Var2;
                    this.X = arrayList3;
                    this.Y = arrayList2;
                    this.Z = arrayList;
                    this.w0 = 1;
                    if (lp.w(g37VarArr, this) == pu3Var3) {
                        return pu3Var3;
                    }
                    ou3Var = ou3Var2;
                }
            }
            ddeVar.getClass();
            hw4 hw4Var = hw4.a;
            return new cu6(hw4Var, hw4Var, hw4Var);
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ArrayList arrayList12 = this.Z;
        ArrayList arrayList13 = this.Y;
        ArrayList arrayList14 = this.X;
        ou3Var = (ou3) this.x0;
        wx3.H(obj);
        arrayList = arrayList12;
        z = z2;
        arrayList3 = arrayList14;
        arrayList2 = arrayList13;
        ddeVar.getClass();
        r(ou3Var, bv6Var, ddeVar, z);
        return new cu6(arrayList, arrayList3, arrayList2);
    }
}
