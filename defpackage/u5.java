package defpackage;

import one.me.android.root.RootController;
import one.me.chats.picker.ActChatPickerCompat;
import one.me.chats.picker.PickerChatController;
import one.me.chatscreen.ChatScreen;
import one.me.sdk.arch.Widget;

/* loaded from: classes.dex */
public final class u5 implements vr3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    private final void c(rr3 rr3Var, rr3 rr3Var2, boolean z) {
    }

    private final void d(rr3 rr3Var, rr3 rr3Var2, boolean z) {
    }

    private final void e(rr3 rr3Var, rr3 rr3Var2, boolean z) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vr3
    public final void a(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        switch (this.a) {
            case 0:
                if (!z && rr3Var == 0 && (rr3Var2 instanceof PickerChatController)) {
                    ((ActChatPickerCompat) this.b).finish();
                    break;
                }
                break;
            case 1:
                if (rr3Var instanceof rg9) {
                    ChatScreen chatScreen = (ChatScreen) this.b;
                    if (!hhd.f(rr3Var, chatScreen)) {
                        xg9.g(chatScreen.X, ((rg9) rr3Var).o());
                        break;
                    }
                }
                break;
            default:
                if (rr3Var2 != null) {
                    RootController rootController = (RootController) this.b;
                    if (rootController.S().a.a.size() > 0 && (rr3Var instanceof Widget) && !((Widget) rr3Var).getE0()) {
                        rootController.S().C();
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.vr3
    public final void b(rr3 rr3Var, rr3 rr3Var2, boolean z) {
        int i = this.a;
    }
}
