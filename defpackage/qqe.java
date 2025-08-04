package defpackage;

import android.content.Context;
import android.os.Parcel;
import java.util.List;

/* loaded from: classes.dex */
public final class qqe implements sqe, i36, n8c, c1g {
    public final Object a;

    public /* synthetic */ qqe(Object obj) {
        this.a = obj;
    }

    @Override // defpackage.i36, defpackage.zhd
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // defpackage.n8c
    public void accept(Object obj, Object obj2) {
        vde vdeVar = (vde) obj2;
        i0g i0gVar = (i0g) ((m0g) obj).o();
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(i0gVar.e);
        int i = kzf.a;
        ree reeVar = (ree) this.a;
        if (reeVar == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            reeVar.writeToParcel(parcelObtain, 0);
        }
        try {
            i0gVar.d.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            vdeVar.b(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // defpackage.sqe
    public tqe b(Context context, z23 z23Var, pv0 pv0Var, z4f z4fVar, lk9 lk9Var, List list, long j) {
        lh4 lh4Var = lh4.a;
        u2b u2bVar = null;
        for (int i = 0; i < list.size(); i++) {
            uw7 uw7Var = (uw7) list.get(i);
            if (uw7Var instanceof u2b) {
                u2bVar = (u2b) uw7Var;
            }
        }
        return new rqe(context, (k4f) this.a, z23Var, z4fVar, pv0Var, lh4Var, lk9Var, true, u2bVar, j);
    }

    @Override // defpackage.i36
    public void e(Throwable th) {
        ((vj4) this.a).u();
    }

    @Override // defpackage.c1g
    public Object n() {
        Context context = (Context) ((t4g) ((c1g) this.a)).a.a;
        if (context != null) {
            return new d6g(context);
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }
}
