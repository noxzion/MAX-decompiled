package defpackage;

import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.SparseArray;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* loaded from: classes.dex */
public final class qc extends Handler {
    public final /* synthetic */ int a = 0;
    public WeakReference b;

    public /* synthetic */ qc() {
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        lb8 lb8Var;
        switch (this.a) {
            case 0:
                int i = message.what;
                if (i == -3 || i == -2 || i == -1) {
                    ((DialogInterface.OnClickListener) message.obj).onClick((DialogInterface) this.b.get(), message.what);
                    break;
                } else if (i == 1) {
                    ((DialogInterface) message.obj).dismiss();
                    break;
                }
                break;
            default:
                s7c s7cVar = (s7c) this.b.get();
                if (s7cVar != null) {
                    int i2 = message.what;
                    int i3 = message.arg1;
                    int i4 = message.arg2;
                    Object obj = message.obj;
                    Bundle bundlePeekData = message.peekData();
                    SparseArray sparseArray = s7cVar.h;
                    t7c t7cVar = null;
                    x7c x7cVar = s7cVar.i;
                    switch (i2) {
                        case 0:
                            if (i3 == s7cVar.g) {
                                s7cVar.g = 0;
                                if (x7cVar.C0 == s7cVar) {
                                    if (x7c.F0) {
                                        x7cVar.toString();
                                    }
                                    x7cVar.l();
                                }
                            }
                            if (((u7c) sparseArray.get(i3)) != null) {
                                sparseArray.remove(i3);
                                break;
                            }
                            break;
                        case 2:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle = (Bundle) obj;
                                if (s7cVar.f == 0 && i3 == s7cVar.g && i4 >= 1) {
                                    s7cVar.g = 0;
                                    s7cVar.f = i4;
                                    pb8 pb8VarB = pb8.b(bundle);
                                    if (x7cVar.C0 == s7cVar) {
                                        if (x7c.F0) {
                                            x7cVar.toString();
                                            Objects.toString(pb8VarB);
                                        }
                                        x7cVar.g(pb8VarB);
                                    }
                                    if (x7cVar.C0 == s7cVar) {
                                        x7cVar.D0 = true;
                                        ArrayList arrayList = x7cVar.z0;
                                        int size = arrayList.size();
                                        for (int i5 = 0; i5 < size; i5++) {
                                            ((t7c) arrayList.get(i5)).b(x7cVar.C0);
                                        }
                                        va8 va8Var = x7cVar.X;
                                        if (va8Var != null) {
                                            s7c s7cVar2 = x7cVar.C0;
                                            int i6 = s7cVar2.d;
                                            s7cVar2.d = i6 + 1;
                                            s7cVar2.b(10, i6, 0, va8Var.a, null);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 3:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle2 = (Bundle) obj;
                                u7c u7cVar = (u7c) sparseArray.get(i3);
                                if (u7cVar != null) {
                                    sparseArray.remove(i3);
                                    u7cVar.a(bundle2);
                                    break;
                                }
                            }
                            break;
                        case 4:
                            if (obj == null || (obj instanceof Bundle)) {
                                if (bundlePeekData != null) {
                                    bundlePeekData.getString("error");
                                }
                                Bundle bundle3 = (Bundle) obj;
                                if (((u7c) sparseArray.get(i3)) != null) {
                                    sparseArray.remove(i3);
                                    Objects.toString(bundle3);
                                    break;
                                }
                            }
                            break;
                        case 5:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle4 = (Bundle) obj;
                                if (s7cVar.f != 0) {
                                    pb8 pb8VarB2 = pb8.b(bundle4);
                                    if (x7cVar.C0 == s7cVar) {
                                        if (x7c.F0) {
                                            x7cVar.toString();
                                            Objects.toString(pb8VarB2);
                                        }
                                        x7cVar.g(pb8VarB2);
                                        break;
                                    }
                                }
                            }
                            break;
                        case 6:
                            if (obj instanceof Bundle) {
                                Bundle bundle5 = (Bundle) obj;
                                u7c u7cVar2 = (u7c) sparseArray.get(i3);
                                if (bundle5 == null || !bundle5.containsKey("routeId")) {
                                    u7cVar2.getClass();
                                    Objects.toString(bundle5);
                                    break;
                                } else {
                                    sparseArray.remove(i3);
                                    u7cVar2.a(bundle5);
                                    break;
                                }
                            }
                            break;
                        case 7:
                            if (obj == null || (obj instanceof Bundle)) {
                                Bundle bundle6 = (Bundle) obj;
                                if (s7cVar.f != 0) {
                                    Bundle bundle7 = (Bundle) bundle6.getParcelable("groupRoute");
                                    ta8 ta8Var = bundle7 != null ? new ta8(bundle7) : null;
                                    ArrayList parcelableArrayList = bundle6.getParcelableArrayList("dynamicRoutes");
                                    ArrayList arrayList2 = new ArrayList();
                                    Iterator it = parcelableArrayList.iterator();
                                    while (it.hasNext()) {
                                        Bundle bundle8 = (Bundle) it.next();
                                        if (bundle8 == null) {
                                            lb8Var = null;
                                        } else {
                                            Bundle bundle9 = bundle8.getBundle("mrDescriptor");
                                            lb8Var = new lb8(bundle9 != null ? new ta8(bundle9) : null, bundle8.getInt("selectionState", 1), bundle8.getBoolean("isUnselectable", false), bundle8.getBoolean("isGroupable", false), bundle8.getBoolean("isTransferable", false));
                                        }
                                        arrayList2.add(lb8Var);
                                    }
                                    if (x7cVar.C0 == s7cVar) {
                                        if (x7c.F0) {
                                            x7cVar.toString();
                                            Objects.toString(arrayList2);
                                        }
                                        Iterator it2 = x7cVar.z0.iterator();
                                        while (true) {
                                            if (it2.hasNext()) {
                                                t7c t7cVar2 = (t7c) it2.next();
                                                if (t7cVar2.a() == i4) {
                                                    t7cVar = t7cVar2;
                                                }
                                            }
                                        }
                                        if (t7cVar instanceof v7c) {
                                            ((v7c) t7cVar).l(ta8Var, arrayList2);
                                            break;
                                        }
                                    }
                                }
                            }
                            break;
                        case 8:
                            if (x7cVar.C0 == s7cVar) {
                                ArrayList arrayList3 = x7cVar.z0;
                                Iterator it3 = arrayList3.iterator();
                                while (true) {
                                    if (it3.hasNext()) {
                                        t7c t7cVar3 = (t7c) it3.next();
                                        if (t7cVar3.a() == i4) {
                                            t7cVar = t7cVar3;
                                        }
                                    }
                                }
                                ss8 ss8Var = x7cVar.E0;
                                if (ss8Var != null && (t7cVar instanceof nb8)) {
                                    nb8 nb8Var = (nb8) t7cVar;
                                    ub8 ub8Var = (ub8) ((y7c) ((ur3) ss8Var.b).c);
                                    if (ub8Var.s == nb8Var) {
                                        ub8Var.h(ub8Var.c(), 2);
                                    }
                                }
                                arrayList3.remove(t7cVar);
                                t7cVar.c();
                                x7cVar.m();
                                break;
                            }
                            break;
                    }
                    if (x7c.F0) {
                        message.toString();
                        break;
                    }
                }
                break;
        }
    }

    public qc(s7c s7cVar) {
        this.b = new WeakReference(s7cVar);
    }
}
