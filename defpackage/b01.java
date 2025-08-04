package defpackage;

import android.widget.PopupWindow;
import one.me.chats.forward.ForwardPickerScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class b01 implements PopupWindow.OnDismissListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ b01(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        Object obj = this.b;
        switch (this.a) {
            case 0:
                ((s16) obj).invoke();
                break;
            case 1:
                dgc dgcVar = ((el1) obj).M0;
                dgcVar.setIconTint(-855638017);
                dgcVar.setMode(yfc.a);
                break;
            case 2:
                ((hl1) obj).N0 = null;
                break;
            case 3:
                s16 s16Var = ((zq3) obj).b;
                if (s16Var != null) {
                    s16Var.invoke();
                    break;
                }
                break;
            default:
                ((ForwardPickerScreen) obj).L0 = null;
                break;
        }
    }
}
