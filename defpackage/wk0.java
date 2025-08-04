package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import one.me.calllist.ui.page.CallHistoryPageScreen;
import one.me.profile.ProfileScreen;
import ru.ok.messages.media.attaches.MessageAttachmentsLayout;
import ru.ok.messages.media.mediabar.MediaBarPreviewLayout;

/* loaded from: classes2.dex */
public final /* synthetic */ class wk0 implements View.OnLongClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wk0(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i = 19;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                return ((xk0) obj).performLongClick();
            case 1:
                fh3 fh3Var = (fh3) obj;
                mod modVar = fh3Var.T0;
                if (modVar != null) {
                    long j = fh3Var.V0;
                    kk9 kk9Var = CallHistoryPageScreen.y0;
                    CallHistoryPageScreen callHistoryPageScreen = (CallHistoryPageScreen) modVar.b;
                    if (!((c71) callHistoryPageScreen.n0().w0.getValue()).a) {
                        callHistoryPageScreen.o0().C0 = Long.valueOf(j);
                        pfa.a(2).e((List) callHistoryPageScreen.w0.getValue()).j(fh3Var).g(dh4.c().getDisplayMetrics().density * 12.0f).build().q(callHistoryPageScreen);
                    }
                }
                return fh3Var.T0 != null;
            case 2:
                ((MediaBarPreviewLayout) obj).X0.getClass();
                return true;
            case 3:
                mn8 mn8Var = ((MessageAttachmentsLayout) obj).a;
                in8 in8Var = mn8Var.D0;
                mn8Var.A0.u(0);
                in8Var.getClass();
                return true;
            case 4:
                ((ie9) obj).o(new ai0(i));
                return true;
            case 5:
                ((bf9) obj).o(new ai0(i));
                return true;
            case 6:
                ((gf9) obj).o(new ai0(i));
                return true;
            case 7:
                fgb fgbVarQ0 = ((ProfileScreen) ((seb) obj).X).q0();
                taf.o(fgbVarQ0.E0, new afb((List) ((l6b) fgbVarQ0.K0.getValue()).l.getValue()));
                return true;
            case 8:
                return ((ubd) obj).performLongClick();
            case 9:
                return ((vfe) obj).performLongClick();
            default:
                m3f m3fVar = (m3f) obj;
                Long l = m3fVar.Z;
                if (l != null) {
                    long jLongValue = l.longValue();
                    i26 i26Var = m3fVar.X;
                    if (i26Var != null) {
                        Long lValueOf = Long.valueOf(jLongValue);
                        ViewGroup viewGroup = (ViewGroup) m3fVar.b;
                        if (viewGroup == null) {
                            viewGroup = null;
                        }
                        i26Var.invoke(lValueOf, viewGroup);
                    }
                }
                return true;
        }
    }
}
