package defpackage;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sd3 {
    public static final String l;
    public static final String m;
    public static final String n;
    public static final String o;
    public static final String p;
    public static final String q;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public final int a;
    public final int b;
    public final nn6 c;
    public final PendingIntent d;
    public final w1d e;
    public final eya f;
    public final eya g;
    public final Bundle h;
    public final Bundle i;
    public final fza j;
    public final ws6 k;

    static {
        int i = oze.a;
        l = Integer.toString(0, 36);
        m = Integer.toString(1, 36);
        n = Integer.toString(2, 36);
        o = Integer.toString(9, 36);
        p = Integer.toString(3, 36);
        q = Integer.toString(4, 36);
        r = Integer.toString(5, 36);
        s = Integer.toString(6, 36);
        t = Integer.toString(11, 36);
        u = Integer.toString(7, 36);
        v = Integer.toString(8, 36);
        w = Integer.toString(10, 36);
    }

    public sd3(int i, int i2, nn6 nn6Var, PendingIntent pendingIntent, ws6 ws6Var, w1d w1dVar, eya eyaVar, eya eyaVar2, Bundle bundle, Bundle bundle2, fza fzaVar) {
        this.a = i;
        this.b = i2;
        this.c = nn6Var;
        this.d = pendingIntent;
        this.k = ws6Var;
        this.e = w1dVar;
        this.f = eyaVar;
        this.g = eyaVar2;
        this.h = bundle;
        this.i = bundle2;
        this.j = fzaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [nn6] */
    public static sd3 a(Bundle bundle) {
        e8c e8cVarJ;
        ln6 ln6Var;
        IBinder binder = bundle.getBinder(w);
        if (binder instanceof rd3) {
            return ((rd3) binder).c;
        }
        int i = bundle.getInt(l, 0);
        int i2 = bundle.getInt(v, 0);
        IBinder binder2 = bundle.getBinder(m);
        binder2.getClass();
        IBinder iBinder = binder2;
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(n);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(o);
        if (parcelableArrayList != null) {
            ts6 ts6VarI = ws6.i();
            for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i3);
                bundle2.getClass();
                ts6VarI.a(t33.b(i2, bundle2));
            }
            e8cVarJ = ts6VarI.j();
        } else {
            po5 po5Var = ws6.b;
            e8cVarJ = e8c.X;
        }
        e8c e8cVar = e8cVarJ;
        Bundle bundle3 = bundle.getBundle(p);
        w1d w1dVarB = bundle3 == null ? w1d.b : w1d.b(bundle3);
        Bundle bundle4 = bundle.getBundle(r);
        eya eyaVarC = bundle4 == null ? eya.b : eya.c(bundle4);
        Bundle bundle5 = bundle.getBundle(q);
        eya eyaVarC2 = bundle5 == null ? eya.b : eya.c(bundle5);
        Bundle bundle6 = bundle.getBundle(s);
        Bundle bundle7 = bundle.getBundle(t);
        Bundle bundle8 = bundle.getBundle(u);
        fza fzaVarR = bundle8 == null ? fza.F : fza.r(i2, bundle8);
        int i4 = me8.i;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof nn6)) {
            ln6 ln6Var2 = new ln6();
            ln6Var2.c = iBinder;
            ln6Var = ln6Var2;
        } else {
            ln6Var = (nn6) iInterfaceQueryLocalInterface;
        }
        return new sd3(i, i2, ln6Var, pendingIntent, e8cVar, w1dVarB, eyaVarC2, eyaVarC, bundle6 == null ? Bundle.EMPTY : bundle6, bundle7 == null ? Bundle.EMPTY : bundle7, fzaVarR);
    }

    public final Bundle b(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt(l, this.a);
        bundle.putBinder(m, this.c.asBinder());
        bundle.putParcelable(n, this.d);
        ws6 ws6Var = this.k;
        if (!ws6Var.isEmpty()) {
            bundle.putParcelableArrayList(o, gt0.M(ws6Var, new ak0(25)));
        }
        w1d w1dVar = this.e;
        w1dVar.getClass();
        Bundle bundle2 = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        rue it = w1dVar.a.iterator();
        while (it.hasNext()) {
            arrayList.add(((v1d) it.next()).b());
        }
        bundle2.putParcelableArrayList(w1d.c, arrayList);
        bundle.putBundle(p, bundle2);
        eya eyaVar = this.f;
        bundle.putBundle(q, eyaVar.f());
        eya eyaVar2 = this.g;
        bundle.putBundle(r, eyaVar2.f());
        bundle.putBundle(s, this.h);
        bundle.putBundle(t, this.i);
        bundle.putBundle(u, this.j.q(am7.s(eyaVar, eyaVar2), false, false).t(i));
        bundle.putInt(v, this.b);
        return bundle;
    }
}
