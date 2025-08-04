package defpackage;

import one.me.android.deeplink.LinkInterceptorWidget;

/* loaded from: classes.dex */
public final /* synthetic */ class gf7 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ LinkInterceptorWidget b;

    public /* synthetic */ gf7(LinkInterceptorWidget linkInterceptorWidget, int i) {
        this.a = i;
        this.b = linkInterceptorWidget;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        LinkInterceptorWidget linkInterceptorWidget = this.b;
        switch (this.a) {
            case 0:
                int i = LinkInterceptorWidget.o;
                return new we1(new r7e(new gf7(linkInterceptorWidget, 1)), new jrf(linkInterceptorWidget, 0));
            default:
                int i2 = LinkInterceptorWidget.o;
                return linkInterceptorWidget.getRouter();
        }
    }
}
