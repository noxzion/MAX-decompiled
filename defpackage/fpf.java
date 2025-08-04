package defpackage;

import kotlin.NoWhenBranchMatchedException;
import one.me.webapp.settings.WebAppsSettingScreen;

/* loaded from: classes2.dex */
public final class fpf implements zof {
    public final /* synthetic */ WebAppsSettingScreen a;

    public fpf(WebAppsSettingScreen webAppsSettingScreen) {
        this.a = webAppsSettingScreen;
    }

    @Override // defpackage.zof
    public final void a(yof yofVar) {
        k77[] k77VarArr = WebAppsSettingScreen.X;
        ipf ipfVar = (ipf) this.a.b.getValue();
        ipfVar.getClass();
        if ((yofVar instanceof wof) || (yofVar instanceof vof)) {
            return;
        }
        if (!(yofVar instanceof xof)) {
            throw new NoWhenBranchMatchedException();
        }
        taf.o(ipfVar.Z, ((xof) yofVar).b);
    }
}
