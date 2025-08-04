package defpackage;

import android.graphics.Rect;
import androidx.recyclerview.widget.RecyclerView;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class w1f extends r6c {
    public final uw8 a;
    public final u16 b;
    public final i26 c;
    public RecyclerView e;
    public final t97 f;
    public final t97 g;
    public final t97 h;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public final float m;
    public boolean n;
    public final ja2 o;
    public final String d = w1f.class.getName();
    public final Rect i = new Rect();

    public w1f(t97 t97Var, t97 t97Var2, v70 v70Var, t97 t97Var3, uw8 uw8Var, b09 b09Var, zv zvVar) {
        this.a = uw8Var;
        this.b = b09Var;
        this.c = zvVar;
        this.f = t97Var;
        this.g = t97Var2;
        this.h = t97Var3;
        this.j = v70Var.a();
        this.k = ((j2b) ((g2b) v70Var.b.getValue())).c.g.getBoolean("app.media.autoplay.gif", true);
        t97 t97Var4 = v70Var.c;
        boolean z = ((Number) t97Var4.getValue()).intValue() == 1;
        this.l = z;
        this.m = z ? 1.0f : 0.6f;
        this.o = new ja2(((Number) t97Var4.getValue()).intValue(), 2, this);
    }

    @Override // defpackage.r6c
    public final void a(RecyclerView recyclerView, int i) {
        if (i != 0) {
            return;
        }
        e(recyclerView, false);
    }

    public final void c() {
        String str = this.d;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, str, "Player autoplay. onMediaProcessingStarted.", null);
        }
        this.n = true;
        if (((gza) this.h.getValue()).a) {
            return;
        }
        this.o.i(-1);
    }

    public final void d(h9f h9fVar, final v1f v1fVar, rz rzVar, MessageModel messageModel, final k7f k7fVar, final v2f v2fVar) {
        h9fVar.o(v1fVar, rzVar, messageModel.a, (messageModel.A0 == null && messageModel.B0 == null && (messageModel.I0 == null || (messageModel.L0 & (-2080374787)) == 0)) ? false : true, true);
        h9fVar.setVideoClickListener(new i26() { // from class: t1f
            @Override // defpackage.i26
            public final Object invoke(Object obj, Object obj2) {
                rz rzVar2 = (rz) obj;
                long jLongValue = ((Long) obj2).longValue();
                boolean z = rzVar2 instanceof qhd;
                k7f k7fVar2 = k7fVar;
                this.b.invoke(new u1f(jLongValue, v1fVar.a, rzVar2, k7fVar2.F0(), z ? 0L : k7fVar2.G0(), v2fVar.c0()));
                return jue.a;
            }
        });
        h9fVar.setVideoLongClickListener(new bk(21, this));
        k7fVar.K0(true);
        k7fVar.g(0.0f);
        k7fVar.H0(v2fVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0316 A[PHI: r0 r18 r31
  0x0316: PHI (r0v24 w1f) = (r0v8 w1f), (r0v8 w1f), (r0v25 w1f) binds: [B:182:0x04ea, B:185:0x04f2, B:118:0x0314] A[DONT_GENERATE, DONT_INLINE]
  0x0316: PHI (r18v2 int) = (r18v1 int), (r18v1 int), (r18v3 int) binds: [B:182:0x04ea, B:185:0x04f2, B:118:0x0314] A[DONT_GENERATE, DONT_INLINE]
  0x0316: PHI (r31v1 boolean) = (r31v0 boolean), (r31v0 boolean), (r31v2 boolean) binds: [B:182:0x04ea, B:185:0x04f2, B:118:0x0314] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0320  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0518  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(androidx.recyclerview.widget.RecyclerView r42, boolean r43) {
        /*
            Method dump skipped, instructions count: 1365
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w1f.e(androidx.recyclerview.widget.RecyclerView, boolean):void");
    }
}
