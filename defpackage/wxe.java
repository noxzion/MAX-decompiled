package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.apache.http.cookie.ClientCookie;

/* loaded from: classes2.dex */
public final class wxe implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ yxe c;

    public /* synthetic */ wxe(yxe yxeVar, pec pecVar, int i) {
        this.a = i;
        this.c = yxeVar;
        this.b = pecVar;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        pxe pxeVar;
        rxe rxeVar;
        ArrayList arrayList;
        pxe pxeVar2;
        int i;
        rxe rxeVar2;
        switch (this.a) {
            case 0:
                Integer numValueOf = null;
                Cursor cursorO = this.c.a.o(this.b, null);
                try {
                    int iO = gp0.o(cursorO, "attach_local_id");
                    int iO2 = gp0.o(cursorO, "prepared_path");
                    int iO3 = gp0.o(cursorO, "file_name");
                    int iO4 = gp0.o(cursorO, "upload_url");
                    int iO5 = gp0.o(cursorO, "upload_progress");
                    int iO6 = gp0.o(cursorO, "total_bytes");
                    int iO7 = gp0.o(cursorO, "upload_status");
                    int iO8 = gp0.o(cursorO, "created_time");
                    int iO9 = gp0.o(cursorO, ClientCookie.PATH_ATTR);
                    int iO10 = gp0.o(cursorO, "last_modified");
                    int iO11 = gp0.o(cursorO, "upload_type");
                    int iO12 = gp0.o(cursorO, "photo_token");
                    int iO13 = gp0.o(cursorO, "attach_id");
                    if (cursorO.moveToFirst()) {
                        tu1 tu1Var = new tu1();
                        if (cursorO.isNull(iO9)) {
                            tu1Var.c = null;
                        } else {
                            tu1Var.c = cursorO.getString(iO9);
                        }
                        tu1Var.b = cursorO.getLong(iO10);
                        tu1Var.a = gp0.w(cursorO.isNull(iO11) ? null : Integer.valueOf(cursorO.getInt(iO11)));
                        if (cursorO.isNull(iO12) && cursorO.isNull(iO13)) {
                            pxeVar = null;
                        } else {
                            pxeVar = new pxe();
                            if (cursorO.isNull(iO12)) {
                                pxeVar.a = null;
                            } else {
                                pxeVar.a = cursorO.getString(iO12);
                            }
                            pxeVar.b = cursorO.getLong(iO13);
                        }
                        gwe gweVar = new gwe();
                        if (cursorO.isNull(iO)) {
                            gweVar.b = null;
                        } else {
                            gweVar.b = cursorO.getString(iO);
                        }
                        if (cursorO.isNull(iO2)) {
                            gweVar.c = null;
                        } else {
                            gweVar.c = cursorO.getString(iO2);
                        }
                        if (cursorO.isNull(iO3)) {
                            gweVar.d = null;
                        } else {
                            gweVar.d = cursorO.getString(iO3);
                        }
                        if (cursorO.isNull(iO4)) {
                            gweVar.e = null;
                        } else {
                            gweVar.e = cursorO.getString(iO4);
                        }
                        gweVar.f = cursorO.getFloat(iO5);
                        gweVar.g = cursorO.getLong(iO6);
                        if (!cursorO.isNull(iO7)) {
                            numValueOf = Integer.valueOf(cursorO.getInt(iO7));
                        }
                        int iIntValue = numValueOf.intValue();
                        rxe[] rxeVarArr = rxe.X;
                        int length = rxeVarArr.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 < length) {
                                rxeVar = rxeVarArr[i2];
                                if (rxeVar.a != iIntValue) {
                                    i2++;
                                }
                            } else {
                                rxeVar = rxe.UNKNOWN;
                            }
                        }
                        gweVar.h = rxeVar;
                        gweVar.j = cursorO.getLong(iO8);
                        gweVar.a = tu1Var;
                        gweVar.i = pxeVar;
                        numValueOf = gweVar;
                    }
                    cursorO.close();
                    return numValueOf;
                } catch (Throwable th) {
                    cursorO.close();
                    throw th;
                }
            default:
                Cursor cursorO2 = this.c.a.o(this.b, null);
                try {
                    int iO14 = gp0.o(cursorO2, "attach_local_id");
                    int iO15 = gp0.o(cursorO2, "prepared_path");
                    int iO16 = gp0.o(cursorO2, "file_name");
                    int iO17 = gp0.o(cursorO2, "upload_url");
                    int iO18 = gp0.o(cursorO2, "upload_progress");
                    int iO19 = gp0.o(cursorO2, "total_bytes");
                    int iO20 = gp0.o(cursorO2, "upload_status");
                    int iO21 = gp0.o(cursorO2, "created_time");
                    int iO22 = gp0.o(cursorO2, ClientCookie.PATH_ATTR);
                    int iO23 = gp0.o(cursorO2, "last_modified");
                    int iO24 = gp0.o(cursorO2, "upload_type");
                    int iO25 = gp0.o(cursorO2, "photo_token");
                    int iO26 = gp0.o(cursorO2, "attach_id");
                    ArrayList arrayList2 = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        tu1 tu1Var2 = new tu1();
                        if (cursorO2.isNull(iO22)) {
                            arrayList = arrayList2;
                            tu1Var2.c = null;
                        } else {
                            arrayList = arrayList2;
                            tu1Var2.c = cursorO2.getString(iO22);
                        }
                        int i3 = iO21;
                        int i4 = iO22;
                        tu1Var2.b = cursorO2.getLong(iO23);
                        tu1Var2.a = gp0.w(cursorO2.isNull(iO24) ? null : Integer.valueOf(cursorO2.getInt(iO24)));
                        if (cursorO2.isNull(iO25) && cursorO2.isNull(iO26)) {
                            i = iO23;
                            pxeVar2 = null;
                        } else {
                            pxeVar2 = new pxe();
                            if (cursorO2.isNull(iO25)) {
                                pxeVar2.a = null;
                            } else {
                                pxeVar2.a = cursorO2.getString(iO25);
                            }
                            i = iO23;
                            pxeVar2.b = cursorO2.getLong(iO26);
                        }
                        gwe gweVar2 = new gwe();
                        if (cursorO2.isNull(iO14)) {
                            gweVar2.b = null;
                        } else {
                            gweVar2.b = cursorO2.getString(iO14);
                        }
                        if (cursorO2.isNull(iO15)) {
                            gweVar2.c = null;
                        } else {
                            gweVar2.c = cursorO2.getString(iO15);
                        }
                        if (cursorO2.isNull(iO16)) {
                            gweVar2.d = null;
                        } else {
                            gweVar2.d = cursorO2.getString(iO16);
                        }
                        if (cursorO2.isNull(iO17)) {
                            gweVar2.e = null;
                        } else {
                            gweVar2.e = cursorO2.getString(iO17);
                        }
                        gweVar2.f = cursorO2.getFloat(iO18);
                        int i5 = iO15;
                        int i6 = iO16;
                        gweVar2.g = cursorO2.getLong(iO19);
                        int iIntValue2 = (cursorO2.isNull(iO20) ? null : Integer.valueOf(cursorO2.getInt(iO20))).intValue();
                        rxe[] rxeVarArr2 = rxe.X;
                        int i7 = iO14;
                        int length2 = rxeVarArr2.length;
                        int i8 = iO17;
                        int i9 = 0;
                        while (true) {
                            if (i9 < length2) {
                                int i10 = length2;
                                rxeVar2 = rxeVarArr2[i9];
                                rxe[] rxeVarArr3 = rxeVarArr2;
                                if (rxeVar2.a != iIntValue2) {
                                    i9++;
                                    length2 = i10;
                                    rxeVarArr2 = rxeVarArr3;
                                }
                            } else {
                                rxeVar2 = rxe.UNKNOWN;
                            }
                        }
                        gweVar2.h = rxeVar2;
                        gweVar2.j = cursorO2.getLong(i3);
                        gweVar2.a = tu1Var2;
                        gweVar2.i = pxeVar2;
                        ArrayList arrayList3 = arrayList;
                        arrayList3.add(gweVar2);
                        iO21 = i3;
                        arrayList2 = arrayList3;
                        iO15 = i5;
                        iO22 = i4;
                        iO23 = i;
                        iO16 = i6;
                        iO14 = i7;
                        iO17 = i8;
                    }
                    ArrayList arrayList4 = arrayList2;
                    cursorO2.close();
                    return arrayList4;
                } catch (Throwable th2) {
                    cursorO2.close();
                    throw th2;
                }
        }
    }

    public final void finalize() {
        switch (this.a) {
            case 0:
                this.b.m();
                break;
            default:
                this.b.m();
                break;
        }
    }
}
