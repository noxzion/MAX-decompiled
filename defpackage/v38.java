package defpackage;

import android.content.Context;
import android.media.session.MediaController;
import android.media.session.MediaSession;
import android.os.RemoteException;
import android.support.v4.media.session.MediaControllerCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class v38 {
    public final MediaController a;
    public final Object b = new Object();
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final uc8 e;

    public v38(Context context, uc8 uc8Var) {
        this.e = uc8Var;
        Object obj = uc8Var.b;
        obj.getClass();
        MediaController mediaController = new MediaController(context, (MediaSession.Token) obj);
        this.a = mediaController;
        if (uc8Var.a() == null) {
            t38 t38Var = new t38(null);
            t38Var.b = new WeakReference(this);
            mediaController.sendCommand(MediaControllerCompat.COMMAND_GET_EXTRA_BINDER, null, t38Var);
        }
    }

    public final void a() {
        mn6 mn6VarA = this.e.a();
        if (mn6VarA == null) {
            return;
        }
        ArrayList arrayList = this.c;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            s48 s48Var = (s48) it.next();
            u38 u38Var = new u38(s48Var);
            this.d.put(s48Var, u38Var);
            s48Var.c = u38Var;
            try {
                mn6VarA.g0(u38Var);
                s48Var.i(13, null, null);
            } catch (RemoteException unused) {
            }
        }
        arrayList.clear();
    }

    public final void b(s48 s48Var) {
        MediaController mediaController = this.a;
        s38 s38Var = s48Var.a;
        s38Var.getClass();
        mediaController.unregisterCallback(s38Var);
        synchronized (this.b) {
            mn6 mn6VarA = this.e.a();
            if (mn6VarA != null) {
                try {
                    u38 u38Var = (u38) this.d.remove(s48Var);
                    if (u38Var != null) {
                        s48Var.c = null;
                        mn6VarA.W(u38Var);
                    }
                } catch (RemoteException unused) {
                }
            } else {
                this.c.remove(s48Var);
            }
        }
    }
}
