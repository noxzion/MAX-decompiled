package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes.dex */
public final class bd1 extends chd {
    public final /* synthetic */ int J0 = 0;
    public final Object K0;
    public final ViewGroup L0;

    public bd1(s1a s1aVar, f fVar) {
        super(s1aVar);
        this.K0 = fVar;
        this.L0 = s1aVar;
    }

    @Override // defpackage.chd
    public final void A(pg7 pg7Var) {
        switch (this.J0) {
            case 0:
                hr1.r(pg7Var);
                ((j91) this.L0).setListener((i91) this.K0);
                break;
            case 1:
                ((rj1) this.L0).setListener((qj1) this.K0);
                break;
            default:
                igd igdVar = pg7Var instanceof igd ? (igd) pg7Var : null;
                if (igdVar != null) {
                    s1a s1aVar = (s1a) this.L0;
                    CharSequence charSequenceA = igdVar.a.a(s1aVar.getContext());
                    if (charSequenceA == null) {
                        charSequenceA = "";
                    }
                    s1aVar.setTextTitle(charSequenceA);
                    CharSequence charSequenceA2 = igdVar.b.a(s1aVar.getContext());
                    CharSequence charSequence = charSequenceA2 != null ? charSequenceA2 : "";
                    s1aVar.setTextSubtitle(charSequence);
                    a24.Z(s1aVar, 300L, new ub(this, 7, charSequence));
                    break;
                }
                break;
        }
    }

    public bd1(FrameLayout frameLayout, i91 i91Var) {
        super(frameLayout);
        this.K0 = i91Var;
        this.L0 = (j91) frameLayout.findViewById(uob.call_invite_opponent_preview);
    }

    public bd1(FrameLayout frameLayout, qj1 qj1Var) {
        super(frameLayout);
        this.K0 = qj1Var;
        this.L0 = (rj1) frameLayout.findViewById(uob.call_copy_link_preview);
    }
}
