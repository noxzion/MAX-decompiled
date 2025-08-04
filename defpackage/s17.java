package defpackage;

import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.coroutines.Continuation;
import one.me.inviteactions.invitebyqr.InviteByQrBottomSheet;

/* loaded from: classes.dex */
public final class s17 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ InviteByQrBottomSheet Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s17(InviteByQrBottomSheet inviteByQrBottomSheet, Continuation continuation) {
        super(2, continuation);
        this.Y = inviteByQrBottomSheet;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        s17 s17Var = (s17) n((mjb) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        s17Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        s17 s17Var = new s17(this.Y, continuation);
        s17Var.X = obj;
        return s17Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        mjb mjbVar = (mjb) this.X;
        InviteByQrBottomSheet inviteByQrBottomSheet = this.Y;
        InviteByQrBottomSheet.z0(inviteByQrBottomSheet).setText(mjbVar.a);
        n0c n0cVar = inviteByQrBottomSheet.E0;
        CharSequence charSequence = mjbVar.b;
        if (charSequence == null || h0e.c0(charSequence)) {
            InviteByQrBottomSheet.A0(inviteByQrBottomSheet).setVisibility(8);
            ((LinearLayout.LayoutParams) InviteByQrBottomSheet.z0(inviteByQrBottomSheet).getLayoutParams()).topMargin = a24.X(27 * dh4.c().getDisplayMetrics().density);
            ((LinearLayout.LayoutParams) ((AppCompatImageView) n0cVar.T0(inviteByQrBottomSheet, InviteByQrBottomSheet.I0[2])).getLayoutParams()).topMargin = a24.X(15 * dh4.c().getDisplayMetrics().density);
        } else {
            InviteByQrBottomSheet.A0(inviteByQrBottomSheet).setVisibility(0);
            float f = 18;
            ((LinearLayout.LayoutParams) InviteByQrBottomSheet.z0(inviteByQrBottomSheet).getLayoutParams()).topMargin = a24.X(dh4.c().getDisplayMetrics().density * f);
            ((LinearLayout.LayoutParams) ((AppCompatImageView) n0cVar.T0(inviteByQrBottomSheet, InviteByQrBottomSheet.I0[2])).getLayoutParams()).topMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
        }
        InviteByQrBottomSheet.A0(inviteByQrBottomSheet).setText(charSequence);
        ((AppCompatImageView) n0cVar.T0(inviteByQrBottomSheet, InviteByQrBottomSheet.I0[2])).setImageBitmap(mjbVar.c);
        return jue.a;
    }
}
