package defpackage;

import one.me.sdk.design.theme.ChromaIllegalApplyThemeException;

/* loaded from: classes2.dex */
public final class do2 extends e0 implements ku3 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ do2(gu3 gu3Var, int i) {
        super(gu3Var);
        this.a = i;
    }

    @Override // defpackage.ku3
    public final void g(hu3 hu3Var, Throwable th) {
        switch (this.a) {
            case 0:
                udd.u("fo2", th, "fail in %s", hu3Var);
                break;
            default:
                ChromaIllegalApplyThemeException chromaIllegalApplyThemeException = th instanceof ChromaIllegalApplyThemeException ? (ChromaIllegalApplyThemeException) th : null;
                if (chromaIllegalApplyThemeException == null) {
                    chromaIllegalApplyThemeException = new ChromaIllegalApplyThemeException(th);
                }
                y0f.a.c().a("ONEME-8759", chromaIllegalApplyThemeException);
                break;
        }
    }
}
