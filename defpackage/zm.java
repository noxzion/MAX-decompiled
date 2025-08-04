package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.PowerManager;

/* loaded from: classes.dex */
public final class zm extends ibe {
    public final /* synthetic */ dn X;
    public final Object Y;
    public final /* synthetic */ int o = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm(dn dnVar, it4 it4Var) {
        super(dnVar);
        this.X = dnVar;
        this.Y = it4Var;
    }

    @Override // defpackage.ibe
    public final IntentFilter A() {
        switch (this.o) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    @Override // defpackage.ibe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int D() {
        /*
            Method dump skipped, instructions count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zm.D():int");
    }

    @Override // defpackage.ibe
    public final void X() throws PackageManager.NameNotFoundException {
        switch (this.o) {
            case 0:
                this.X.l(true, true);
                break;
            default:
                this.X.l(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm(dn dnVar, Context context) {
        super(dnVar);
        this.X = dnVar;
        this.Y = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
