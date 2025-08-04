package defpackage;

import androidx.viewpager2.widget.ViewPager2;
import one.me.chatmedia.viewer.ChatMediaViewerScreen;

/* loaded from: classes.dex */
public final class rf2 implements s16 {
    public final /* synthetic */ ChatMediaViewerScreen a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ag2 c;

    public rf2(ChatMediaViewerScreen chatMediaViewerScreen, int i, ag2 ag2Var) {
        this.a = chatMediaViewerScreen;
        this.b = i;
        this.c = ag2Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        String name = this.a.getClass().getName();
        ag2 ag2Var = this.c;
        int i = this.b;
        ChatMediaViewerScreen chatMediaViewerScreen = this.a;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            tn7 tn7Var = tn7.X;
            int i2 = ag2Var.b;
            int iJ = chatMediaViewerScreen.H0.j();
            int size = ag2Var.a.size();
            StringBuilder sbI = rf0.i("Media viewer. Pager, after submitList \n                        |initPos:", i2, ", \n                        |prevItemsA:", i, ", \n                        |itemsA:");
            sbI.append(iJ);
            sbI.append(", \n                        |items:");
            sbI.append(size);
            fn6Var.d(tn7Var, name, i0e.E(sbI.toString()), null);
        }
        if (this.b == 0 && (!this.c.a.isEmpty()) && this.c.b >= 0) {
            ChatMediaViewerScreen chatMediaViewerScreen2 = this.a;
            chatMediaViewerScreen2.getClass();
            ((ViewPager2) chatMediaViewerScreen2.B0.T0(chatMediaViewerScreen2, ChatMediaViewerScreen.O0[5])).e(this.c.b, false);
        }
        return jue.a;
    }
}
