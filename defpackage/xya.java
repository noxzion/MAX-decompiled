package defpackage;

import android.os.Handler;
import android.os.Message;
import java.util.TreeMap;

/* loaded from: classes.dex */
public final class xya implements Handler.Callback {
    public boolean X;
    public boolean Y;
    public final Object Z;
    public final /* synthetic */ int a;
    public final Handler b;
    public final TreeMap c;
    public boolean o;
    public final Object w0;
    public final Object x0;
    public Object y0;

    public xya(dy3 dy3Var, c9 c9Var, l34 l34Var) {
        this.a = 0;
        this.y0 = dy3Var;
        this.w0 = c9Var;
        this.Z = l34Var;
        this.c = new TreeMap();
        this.b = mze.m(this);
        this.x0 = new xo(1);
    }

    public wya a() {
        return new wya(this, (l34) this.Z);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        switch (this.a) {
            case 0:
                if (!this.Y) {
                    if (message.what == 1) {
                        tya tyaVar = (tya) message.obj;
                        long j = tyaVar.a;
                        TreeMap treeMap = this.c;
                        long j2 = tyaVar.b;
                        Long l = (Long) treeMap.get(Long.valueOf(j2));
                        if (l != null) {
                            if (l.longValue() > j) {
                                treeMap.put(Long.valueOf(j2), Long.valueOf(j));
                                break;
                            }
                        } else {
                            treeMap.put(Long.valueOf(j2), Long.valueOf(j));
                            break;
                        }
                    }
                }
                break;
            default:
                if (!this.Y) {
                    if (message.what == 1) {
                        uya uyaVar = (uya) message.obj;
                        long j3 = uyaVar.a;
                        TreeMap treeMap2 = this.c;
                        long j4 = uyaVar.b;
                        Long l2 = (Long) treeMap2.get(Long.valueOf(j4));
                        if (l2 != null) {
                            if (l2.longValue() > j3) {
                                treeMap2.put(Long.valueOf(j4), Long.valueOf(j3));
                                break;
                            }
                        } else {
                            treeMap2.put(Long.valueOf(j4), Long.valueOf(j3));
                            break;
                        }
                    }
                }
                break;
        }
        return true;
    }

    public xya(ey3 ey3Var, u5g u5gVar, l34 l34Var) {
        this.a = 1;
        this.y0 = ey3Var;
        this.w0 = u5gVar;
        this.Z = l34Var;
        this.c = new TreeMap();
        this.b = oze.o(this);
        this.x0 = new yo(1);
    }
}
