package one.me.android.deeplink;

import android.content.Intent;
import android.os.Bundle;
import defpackage.a06;
import defpackage.az1;
import defpackage.bm3;
import defpackage.efc;
import defpackage.lr4;
import defpackage.nob;
import defpackage.nya;
import defpackage.o2a;
import defpackage.r5;
import defpackage.sgc;
import defpackage.x87;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lone/me/android/deeplink/NewWidgetActivity;", "Lr5;", "Lefc;", "<init>", "()V", "oneme_playGoogleRelease"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes.dex */
public final class NewWidgetActivity extends r5 implements efc {
    public static final /* synthetic */ int Z0 = 0;
    public sgc Y0;

    @Override // defpackage.r5
    public final String Z() {
        return null;
    }

    @Override // defpackage.r5
    public final void d0() {
    }

    @Override // defpackage.efc
    public final sgc g() {
        sgc sgcVar = this.Y0;
        if (sgcVar != null) {
            return sgcVar;
        }
        return null;
    }

    @Override // defpackage.efc
    /* renamed from: h */
    public final boolean getZ0() {
        return false;
    }

    @Override // defpackage.r5
    public final boolean h0() {
        return true;
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) {
        az1 az1VarB = x87.b(this);
        az1VarB.setId(nob.root);
        setContentView(az1VarB);
        lr4.a(this);
        super.onCreate(bundle);
        sgc sgcVarC = bm3.c(this, az1VarB, bundle);
        sgcVarC.e = 1;
        sgcVarC.Q(false);
        this.Y0 = sgcVarC;
        o2a.a.o().g(new nya(this, 11, a06.t(this)));
        a06.G(this, null);
    }

    @Override // defpackage.r5, defpackage.e83, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        a06.h(a06.t(this));
        o2a.a.o().g(new nya(this, 10, intent));
        a06.G(this, intent);
    }
}
