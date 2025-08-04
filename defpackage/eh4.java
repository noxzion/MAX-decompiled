package defpackage;

import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class eh4 extends w4 {
    public final /* synthetic */ int b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eh4(hnc hncVar, int i) {
        super(hncVar);
        this.b = i;
    }

    @Override // defpackage.w4
    public ArrayList a(Class cls) {
        switch (this.b) {
            case 1:
                return this.a.c(cls);
            default:
                return super.a(cls);
        }
    }
}
