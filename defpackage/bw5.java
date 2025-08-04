package defpackage;

import one.me.chats.forward.ForwardPickerScreen;
import one.me.chats.picker.PickerChatController;
import one.me.chatscreen.mediabar.MediaBarWidget;
import one.me.sdk.arch.Widget;
import one.me.sharedata.ShareDataPickerScreen;

/* loaded from: classes.dex */
public final class bw5 implements d87 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Widget b;

    public /* synthetic */ bw5(Widget widget, int i) {
        this.a = i;
        this.b = widget;
    }

    @Override // defpackage.d87
    public final void m() {
        Widget widget = this.b;
        switch (this.a) {
            case 0:
                nl0 nl0Var = ((ForwardPickerScreen) widget).E0;
                if (nl0Var.a()) {
                    ((jq8) nl0Var.getValue()).e(false);
                    break;
                }
                break;
            case 1:
                k77[] k77VarArr = MediaBarWidget.h1;
                ((MediaBarWidget) widget).v0().e(false);
                break;
            case 2:
                nl0 nl0Var2 = ((PickerChatController) widget).y0;
                if (nl0Var2.a()) {
                    ((jq8) nl0Var2.getValue()).e(false);
                    break;
                }
                break;
            default:
                nl0 nl0Var3 = ((ShareDataPickerScreen) widget).B0;
                if (nl0Var3.a()) {
                    ((jq8) nl0Var3.getValue()).e(false);
                    break;
                }
                break;
        }
    }
}
