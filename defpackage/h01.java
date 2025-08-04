package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h01 extends FrameLayout {
    public final t97 a;
    public final t97 b;
    public final t97 c;

    public h01(final Context context) {
        super(context, null);
        this.a = ez3.O(3, new a01(1));
        final int i = 0;
        this.b = ez3.O(3, new s16() { // from class: g01
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                    case 0:
                        f01 f01Var = new f01(context, null);
                        h01 h01Var = this;
                        f01Var.setLayoutParams(h01Var.getLayoutParams());
                        h01Var.removeAllViews();
                        h01Var.addView(f01Var);
                        return f01Var;
                    default:
                        zz0 zz0Var = new zz0(context, null);
                        h01 h01Var2 = this;
                        zz0Var.setLayoutParams(h01Var2.getLayoutParams());
                        h01Var2.removeAllViews();
                        h01Var2.addView(zz0Var);
                        return zz0Var;
                }
            }
        });
        final int i2 = 1;
        this.c = ez3.O(3, new s16() { // from class: g01
            @Override // defpackage.s16
            public final Object invoke() {
                switch (i2) {
                    case 0:
                        f01 f01Var = new f01(context, null);
                        h01 h01Var = this;
                        f01Var.setLayoutParams(h01Var.getLayoutParams());
                        h01Var.removeAllViews();
                        h01Var.addView(f01Var);
                        return f01Var;
                    default:
                        zz0 zz0Var = new zz0(context, null);
                        h01 h01Var2 = this;
                        zz0Var.setLayoutParams(h01Var2.getLayoutParams());
                        h01Var2.removeAllViews();
                        h01Var2.addView(zz0Var);
                        return zz0Var;
                }
            }
        });
    }

    private final f01 getNewCallBottomPanel() {
        return (f01) this.b.getValue();
    }

    private final zz0 getOldCallBottomPanel() {
        return (zz0) this.c.getValue();
    }

    public final void a() {
        if (!d()) {
            getOldCallBottomPanel().y();
            return;
        }
        f01 newCallBottomPanel = getNewCallBottomPanel();
        jme jmeVar = newCallBottomPanel.V0;
        if (jmeVar != null) {
            jmeVar.dismiss();
        }
        jme jmeVar2 = newCallBottomPanel.W0;
        if (jmeVar2 != null) {
            jmeVar2.dismiss();
        }
        newCallBottomPanel.V0 = null;
        newCallBottomPanel.W0 = null;
    }

    public final void b() {
        if (d()) {
            jme jmeVar = getNewCallBottomPanel().V0;
            if (jmeVar != null) {
                jmeVar.a();
                return;
            }
            return;
        }
        jme jmeVar2 = getOldCallBottomPanel().U0;
        if (jmeVar2 != null) {
            jmeVar2.a();
        }
    }

    public final void c() {
        jme jmeVar;
        if (!d() || (jmeVar = getNewCallBottomPanel().W0) == null) {
            return;
        }
        jmeVar.a();
    }

    public final boolean d() {
        return ((Boolean) this.a.getValue()).booleanValue();
    }

    public final void e(ArrayList arrayList) {
        if (d()) {
            return;
        }
        getOldCallBottomPanel().B(arrayList);
    }

    public final void f() {
        if (!d()) {
            getOldCallBottomPanel().C();
            return;
        }
        f01 newCallBottomPanel = getNewCallBottomPanel();
        jme jmeVar = newCallBottomPanel.V0;
        hge hgeVar = new hge(r1a.I1);
        int i = n1a.V;
        newCallBottomPanel.V0 = newCallBottomPanel.x(jmeVar, newCallBottomPanel.O0, hgeVar, new c01(newCallBottomPanel, 1), Integer.valueOf(i));
    }

    public final void g(lg7 lg7Var) {
        if (d()) {
            return;
        }
        getOldCallBottomPanel().F(lg7Var);
    }

    public final void h() {
        if (d()) {
            f01 newCallBottomPanel = getNewCallBottomPanel();
            newCallBottomPanel.W0 = newCallBottomPanel.x(newCallBottomPanel.W0, newCallBottomPanel.Q0, new hge(r1a.J1), new c01(newCallBottomPanel, 2), null);
        }
    }

    public final void setAudioInfo(l31 l31Var) {
        if (d()) {
            getNewCallBottomPanel().setAudioInfo(l31Var);
        } else {
            getOldCallBottomPanel().setAudioInfo(l31Var);
        }
    }

    public final void setClickListener(e01 e01Var) {
        if (d()) {
            getNewCallBottomPanel().setClickListener(e01Var);
        } else {
            getOldCallBottomPanel().setClickListener(e01Var);
        }
    }

    public final void setMicrophoneEnabled(hy7 hy7Var) {
        if (d()) {
            getNewCallBottomPanel().setMicrophoneEnabled(hy7Var);
        } else {
            getOldCallBottomPanel().setMicrophoneEnabled(hy7Var);
        }
    }

    public final void setRaiseHand(hy7 hy7Var) {
        if (d()) {
            getNewCallBottomPanel().setRaiseHand(hy7Var);
        }
    }

    public final void setVideoEnabled(hy7 hy7Var) {
        if (d()) {
            getNewCallBottomPanel().setVideoEnabled(hy7Var);
        } else {
            getOldCallBottomPanel().setVideoEnabled(hy7Var);
        }
    }

    public final void setVolumeMicrophone(float f) {
        if (d()) {
            getNewCallBottomPanel().setVolumeMicrophone(f);
        }
    }
}
