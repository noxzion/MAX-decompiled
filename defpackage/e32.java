package defpackage;

import android.view.View;
import android.widget.ImageView;

/* loaded from: classes2.dex */
public final class e32 extends qc2 {
    public final /* synthetic */ int J0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e32(View view, int i) {
        super(view);
        this.J0 = i;
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        switch (this.J0) {
            case 0:
                jh8 jh8Var = (jh8) pg7Var;
                ua2 ua2Var = (ua2) this.a;
                ua2Var.setId((int) jh8Var.a);
                ua2Var.setupAudio(jh8Var);
                break;
            case 1:
                G((oh8) pg7Var);
                break;
            default:
                qh8 qh8Var = (qh8) pg7Var;
                td2 td2Var = (td2) this.a;
                td2Var.setId((int) qh8Var.a);
                td2Var.setItem(qh8Var);
                break;
        }
    }

    @Override // defpackage.chd
    public void D() {
        switch (this.J0) {
            case 0:
                ua2 ua2Var = (ua2) this.a;
                ua2Var.removeOnAttachStateChangeListener(ua2Var.O0);
                g37 g37Var = ua2Var.P0;
                if (g37Var != null) {
                    g37Var.cancel(null);
                }
                ua2Var.P0 = null;
                ua2Var.Q0 = null;
                break;
        }
    }

    @Override // defpackage.qc2
    public final void F(rh8 rh8Var, u16 u16Var, i26 i26Var) {
        switch (this.J0) {
            case 0:
                jh8 jh8Var = (jh8) rh8Var;
                View view = this.a;
                ua2 ua2Var = (ua2) view;
                ua2 ua2Var2 = (ua2) view;
                ua2Var2.setId((int) jh8Var.a);
                ua2Var2.setupAudio(jh8Var);
                a24.Z(ua2Var, 300L, new ub(u16Var, 9, jh8Var));
                ua2Var.setOnLongClickListener(new d32(i26Var, jh8Var, this, 0));
                break;
            case 1:
                oh8 oh8Var = (oh8) rh8Var;
                mc2 mc2Var = (mc2) this.a;
                G(oh8Var);
                a24.Z(mc2Var, 300L, new ub(u16Var, 11, oh8Var));
                mc2Var.setOnLongClickListener(new d32(i26Var, oh8Var, this, 1));
                break;
            default:
                qh8 qh8Var = (qh8) rh8Var;
                View view2 = this.a;
                td2 td2Var = (td2) view2;
                td2 td2Var2 = (td2) view2;
                td2Var2.setId((int) qh8Var.a);
                td2Var2.setItem(qh8Var);
                a24.Z(td2Var, 300L, new ub(u16Var, 12, qh8Var));
                td2Var.setOnLongClickListener(new d32(i26Var, qh8Var, this, 2));
                break;
        }
    }

    public void G(oh8 oh8Var) {
        mc2 mc2Var = (mc2) this.a;
        mc2Var.setId((int) oh8Var.a);
        mz9 mz9Var = mc2Var.P0;
        String str = oh8Var.o;
        if (str == null || str.length() == 0) {
            mz9Var.setAvatarUrl(null);
            zd5 zd5Var = (zd5) mc2Var.O0.getValue();
            zd5Var.a(oh8Var.A0);
            mz9.h(mz9Var, zd5Var, ez9.a, 4);
        } else {
            mz9.h(mz9Var, mc2Var.N0, fz9.a, 28);
            mz9Var.setAvatarUrl(str);
        }
        nh8 nh8Var = oh8Var.z0;
        if ((nh8Var instanceof kh8) && ((kh8) nh8Var).b) {
            ImageView imageView = mc2Var.R0;
            imageView.setAlpha(0.0f);
            imageView.animate().alpha(1.0f).setDuration(500L).withStartAction(new lc2(mc2Var, imageView, 0)).withEndAction(new lc2(imageView, mc2Var));
        } else {
            mc2Var.setFileDownloadStatus(nh8Var);
        }
        mc2Var.setTitle(oh8Var.X);
        mc2Var.setFileDescription(((Object) oh8Var.Y) + " · " + ((Object) nh8Var.a().a(mc2Var.getContext())));
    }
}
