package defpackage;

import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gre extends fre {
    public final /* synthetic */ yr a;
    public final /* synthetic */ hre b;

    public gre(hre hreVar, yr yrVar) {
        this.b = hreVar;
        this.a = yrVar;
    }

    @Override // defpackage.fre, defpackage.zqe
    public final void c(cre creVar) {
        ((ArrayList) this.a.get(this.b.b)).remove(creVar);
        creVar.E(this);
    }
}
