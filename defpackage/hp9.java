package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.support.v4.app.INotificationSideChannel;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes.dex */
public final class hp9 implements Handler.Callback, ServiceConnection {
    public final Context a;
    public final Handler b;
    public final HashMap c = new HashMap();
    public HashSet o = new HashSet();

    public hp9(Context context) {
        this.a = context;
        HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
        handlerThread.start();
        this.b = new Handler(handlerThread.getLooper(), this);
    }

    public final void a(gp9 gp9Var) {
        boolean z;
        ArrayDeque arrayDeque;
        boolean zIsLoggable = Log.isLoggable("NotifManCompat", 3);
        ComponentName componentName = gp9Var.a;
        if (zIsLoggable) {
            Objects.toString(componentName);
            gp9Var.d.size();
        }
        if (gp9Var.d.isEmpty()) {
            return;
        }
        if (gp9Var.b) {
            z = true;
        } else {
            Intent component = new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(componentName);
            Context context = this.a;
            boolean zBindService = context.bindService(component, this, 33);
            gp9Var.b = zBindService;
            if (zBindService) {
                gp9Var.e = 0;
            } else {
                Objects.toString(componentName);
                context.unbindService(this);
            }
            z = gp9Var.b;
        }
        if (!z || gp9Var.c == null) {
            b(gp9Var);
            return;
        }
        while (true) {
            arrayDeque = gp9Var.d;
            ep9 ep9Var = (ep9) arrayDeque.peek();
            if (ep9Var == null) {
                break;
            }
            try {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    ep9Var.toString();
                }
                ep9Var.a(gp9Var.c);
                arrayDeque.remove();
            } catch (DeadObjectException unused) {
                if (Log.isLoggable("NotifManCompat", 3)) {
                    Objects.toString(componentName);
                }
            } catch (RemoteException unused2) {
                Objects.toString(componentName);
            }
        }
        if (arrayDeque.isEmpty()) {
            return;
        }
        b(gp9Var);
    }

    public final void b(gp9 gp9Var) {
        Handler handler = this.b;
        ComponentName componentName = gp9Var.a;
        if (handler.hasMessages(3, componentName)) {
            return;
        }
        int i = gp9Var.e + 1;
        gp9Var.e = i;
        if (i <= 6) {
            handler.sendMessageDelayed(handler.obtainMessage(3, componentName), (1 << r2) * 1000);
            return;
        }
        ArrayDeque arrayDeque = gp9Var.d;
        arrayDeque.size();
        Objects.toString(componentName);
        arrayDeque.clear();
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        HashSet hashSet;
        int i = message.what;
        if (i != 0) {
            if (i == 1) {
                fp9 fp9Var = (fp9) message.obj;
                ComponentName componentName = fp9Var.a;
                IBinder iBinder = fp9Var.b;
                gp9 gp9Var = (gp9) this.c.get(componentName);
                if (gp9Var != null) {
                    gp9Var.c = INotificationSideChannel.Stub.asInterface(iBinder);
                    gp9Var.e = 0;
                    a(gp9Var);
                }
                return true;
            }
            if (i != 2) {
                if (i != 3) {
                    return false;
                }
                gp9 gp9Var2 = (gp9) this.c.get((ComponentName) message.obj);
                if (gp9Var2 != null) {
                    a(gp9Var2);
                }
                return true;
            }
            gp9 gp9Var3 = (gp9) this.c.get((ComponentName) message.obj);
            if (gp9Var3 != null) {
                if (gp9Var3.b) {
                    this.a.unbindService(this);
                    gp9Var3.b = false;
                }
                gp9Var3.c = null;
            }
            return true;
        }
        ep9 ep9Var = (ep9) message.obj;
        String string = Settings.Secure.getString(this.a.getContentResolver(), "enabled_notification_listeners");
        synchronized (ip9.c) {
            if (string != null) {
                try {
                    if (!string.equals(ip9.d)) {
                        String[] strArrSplit = string.split(":", -1);
                        HashSet hashSet2 = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet2.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        ip9.e = hashSet2;
                        ip9.d = string;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            hashSet = ip9.e;
        }
        if (!hashSet.equals(this.o)) {
            this.o = hashSet;
            List<ResolveInfo> listQueryIntentServices = this.a.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet hashSet3 = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (hashSet.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName2 = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        componentName2.toString();
                    } else {
                        hashSet3.add(componentName2);
                    }
                }
            }
            Iterator it = hashSet3.iterator();
            while (it.hasNext()) {
                ComponentName componentName3 = (ComponentName) it.next();
                if (!this.c.containsKey(componentName3)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName3);
                    }
                    this.c.put(componentName3, new gp9(componentName3));
                }
            }
            Iterator it2 = this.c.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet3.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(entry.getKey());
                    }
                    gp9 gp9Var4 = (gp9) entry.getValue();
                    if (gp9Var4.b) {
                        this.a.unbindService(this);
                        gp9Var4.b = false;
                    }
                    gp9Var4.c = null;
                    it2.remove();
                }
            }
        }
        for (gp9 gp9Var5 : this.c.values()) {
            gp9Var5.d.add(ep9Var);
            a(gp9Var5);
        }
        return true;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.b.obtainMessage(1, new fp9(componentName, iBinder)).sendToTarget();
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        if (Log.isLoggable("NotifManCompat", 3)) {
            Objects.toString(componentName);
        }
        this.b.obtainMessage(2, componentName).sendToTarget();
    }
}
