package defpackage;

import ru.ok.messages.video.widgets.FloatingVideoView;

/* loaded from: classes2.dex */
public final /* synthetic */ class iwa implements lj5 {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ jwa b;

    public /* synthetic */ iwa(jwa jwaVar) {
        this.b = jwaVar;
    }

    @Override // defpackage.lj5
    public final void a() {
        switch (this.a) {
            case 0:
                this.b.j(true);
                break;
            default:
                FloatingVideoView floatingVideoView = this.b.G0;
                if (floatingVideoView != null) {
                    floatingVideoView.getContext();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ iwa(jwa jwaVar, xm8 xm8Var, o10 o10Var) {
        this.b = jwaVar;
    }
}
