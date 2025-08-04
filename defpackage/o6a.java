package defpackage;

import android.content.Context;
import android.os.Handler;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class o6a extends xh0 {
    public static final /* synthetic */ int o = 0;
    public final g15 h;
    public final knc i;
    public final pae j;
    public final r7e k;
    public final r7e l;
    public final r7e m;
    public final AtomicBoolean n;

    public o6a(Context context, g15 g15Var, mg5 mg5Var, xzc xzcVar, zz9 zz9Var, knc kncVar, pae paeVar) {
        super(context, mg5Var.b, mg5Var, xzcVar, zz9Var, g15Var);
        this.h = g15Var;
        this.i = kncVar;
        this.j = paeVar;
        final int i = 0;
        this.k = new r7e(new s16(this) { // from class: m6a
            public final /* synthetic */ o6a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        return n1g.a(((n3a) this.b.j).b());
                    default:
                        o6a o6aVar = this.b;
                        return new lkc(o6aVar.i, ((n3a) o6aVar.j).b());
                }
            }
        });
        this.l = new r7e(new qk8(14, xzcVar));
        final int i2 = 1;
        this.m = new r7e(new s16(this) { // from class: m6a
            public final /* synthetic */ o6a b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        return n1g.a(((n3a) this.b.j).b());
                    default:
                        o6a o6aVar = this.b;
                        return new lkc(o6aVar.i, ((n3a) o6aVar.j).b());
                }
            }
        });
        this.n = new AtomicBoolean();
    }

    public final boolean e(String str, String str2, float f, float f2, rjb rjbVar, boolean z, are areVar) {
        AtomicBoolean atomicBoolean = this.n;
        boolean zA = true;
        atomicBoolean.set(true);
        CopyOnWriteArraySet copyOnWriteArraySet = this.g;
        boolean zIsEmpty = copyOnWriteArraySet.isEmpty();
        Handler handler = this.f;
        if (!zIsEmpty) {
            final int i = 1;
            handler.post(new Runnable() { // from class: wh0
                @Override // java.lang.Runnable
                public final void run() {
                    switch (i) {
                        case 0:
                            Iterator it = this.g.iterator();
                            while (it.hasNext()) {
                                w1f w1fVar = (w1f) it.next();
                                String str3 = w1fVar.d;
                                fn6 fn6Var = udd.e;
                                if (fn6Var != null && fn6Var.c()) {
                                    fn6Var.d(tn7.X, str3, "Player autoplay. onMediaProcessingFinished.", null);
                                }
                                w1fVar.n = false;
                                RecyclerView recyclerView = w1fVar.e;
                                if (recyclerView != null) {
                                    w1fVar.e(recyclerView, false);
                                }
                            }
                            break;
                        default:
                            Iterator it2 = this.g.iterator();
                            while (it2.hasNext()) {
                                ((w1f) it2.next()).c();
                            }
                            break;
                    }
                }
            });
        }
        try {
            if (!((Boolean) ((ag8) this.l.getValue()).d.getValue()).booleanValue() || !g(str, str2, f, f2, rjbVar, z, areVar)) {
                zA = k3f.a(this.a, this.h, str, str2, f, f2, rjbVar, z, new mod(24, areVar));
            }
            return zA;
        } finally {
            atomicBoolean.set(false);
            if (!copyOnWriteArraySet.isEmpty()) {
                final int i2 = 0;
                handler.post(new Runnable() { // from class: wh0
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i2) {
                            case 0:
                                Iterator it = this.g.iterator();
                                while (it.hasNext()) {
                                    w1f w1fVar = (w1f) it.next();
                                    String str3 = w1fVar.d;
                                    fn6 fn6Var = udd.e;
                                    if (fn6Var != null && fn6Var.c()) {
                                        fn6Var.d(tn7.X, str3, "Player autoplay. onMediaProcessingFinished.", null);
                                    }
                                    w1fVar.n = false;
                                    RecyclerView recyclerView = w1fVar.e;
                                    if (recyclerView != null) {
                                        w1fVar.e(recyclerView, false);
                                    }
                                }
                                break;
                            default:
                                Iterator it2 = this.g.iterator();
                                while (it2.hasNext()) {
                                    ((w1f) it2.next()).c();
                                }
                                break;
                        }
                    }
                });
            }
        }
    }

    public final void f(String str, boolean z) {
        if (z) {
            a06.u().g(tr6.b(str));
        } else {
            a06.u().f(tr6.b(str), null);
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02f8 A[Catch: all -> 0x02fe, MediaTransformException -> 0x0300, TRY_LEAVE, TryCatch #12 {MediaTransformException -> 0x0300, all -> 0x02fe, blocks: (B:139:0x02e1, B:141:0x02f8), top: B:216:0x02e1 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x033e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0424 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0426  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g(java.lang.String r42, java.lang.String r43, float r44, float r45, defpackage.rjb r46, boolean r47, defpackage.are r48) {
        /*
            Method dump skipped, instructions count: 1180
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o6a.g(java.lang.String, java.lang.String, float, float, rjb, boolean, are):boolean");
    }
}
