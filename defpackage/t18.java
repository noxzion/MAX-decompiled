package defpackage;

import android.os.Bundle;
import android.support.v4.media.MediaBrowserCompat;
import android.support.v4.os.ResultReceiver;

/* loaded from: classes.dex */
public final class t18 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ u18 b;
    public final /* synthetic */ ResultReceiver c;
    public final /* synthetic */ x3a o;

    public t18(x3a x3aVar, v18 v18Var, String str, ResultReceiver resultReceiver) {
        this.o = x3aVar;
        this.b = v18Var;
        this.c = resultReceiver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ResultReceiver resultReceiver = this.c;
        x3a x3aVar = this.o;
        u18 u18Var = this.b;
        switch (this.a) {
            case 0:
                l18 l18Var = (l18) ((wd8) x3aVar.b).X.get(((v18) u18Var).a.getBinder());
                if (l18Var != null) {
                    wd8 wd8Var = (wd8) x3aVar.b;
                    wd8Var.getClass();
                    wd8Var.Y = l18Var;
                    if ((2 & 2) != 0) {
                        resultReceiver.send(-1, null);
                    } else {
                        Bundle bundle = new Bundle();
                        int i = MediaBrowserCompat.MediaItem.FLAG_BROWSABLE;
                        bundle.putParcelable("media_item", null);
                        resultReceiver.send(0, bundle);
                    }
                    wd8Var.Y = null;
                    break;
                }
                break;
            default:
                l18 l18Var2 = (l18) ((wd8) x3aVar.b).X.get(((v18) u18Var).a.getBinder());
                if (l18Var2 != null) {
                    wd8 wd8Var2 = (wd8) x3aVar.b;
                    wd8Var2.getClass();
                    wd8Var2.Y = l18Var2;
                    resultReceiver.send(-1, null);
                    wd8Var2.Y = null;
                    break;
                }
                break;
        }
    }

    public t18(x3a x3aVar, v18 v18Var, String str, Bundle bundle, ResultReceiver resultReceiver) {
        this.o = x3aVar;
        this.b = v18Var;
        this.c = resultReceiver;
    }
}
