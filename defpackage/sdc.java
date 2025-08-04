package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.concurrent.Callable;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class sdc implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ udc c;

    public /* synthetic */ sdc(udc udcVar, pec pecVar, int i) {
        this.a = i;
        this.c = udcVar;
        this.b = pecVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        int i;
        List listA;
        pec pecVar;
        int iO;
        int iO2;
        int iO3;
        int iO4;
        int iO5;
        int iO6;
        int iO7;
        int iO8;
        int iO9;
        int iO10;
        int iO11;
        int iO12;
        int iO13;
        int i2;
        List listA2;
        pec pecVar2;
        int i3;
        List listA3;
        Cursor cursorO;
        List list = hw4.a;
        pec pecVar3 = this.b;
        udc udcVar = this.c;
        switch (this.a) {
            case 0:
                Cursor cursorO2 = udcVar.a.o(pecVar3, null);
                try {
                    int iO14 = gp0.o(cursorO2, "id");
                    int iO15 = gp0.o(cursorO2, "title");
                    int iO16 = gp0.o(cursorO2, "emoji");
                    int iO17 = gp0.o(cursorO2, "order");
                    int iO18 = gp0.o(cursorO2, "filters");
                    int iO19 = gp0.o(cursorO2, "isHiddenForAllFolder");
                    int iO20 = gp0.o(cursorO2, "hideIfEmpty");
                    int iO21 = gp0.o(cursorO2, "elements");
                    int iO22 = gp0.o(cursorO2, "creatorId");
                    int iO23 = gp0.o(cursorO2, "filterSubjects");
                    int iO24 = gp0.o(cursorO2, "widgets");
                    int iO25 = gp0.o(cursorO2, "options");
                    int iO26 = gp0.o(cursorO2, "isRemoved");
                    ArrayList arrayList = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        String string = cursorO2.isNull(iO14) ? null : cursorO2.getString(iO14);
                        String string2 = cursorO2.isNull(iO15) ? null : cursorO2.getString(iO15);
                        String string3 = cursorO2.isNull(iO16) ? null : cursorO2.getString(iO16);
                        int i4 = cursorO2.getInt(iO17);
                        EnumSet enumSetM = kjd.M(cursorO2.isNull(iO18) ? null : cursorO2.getString(iO18));
                        boolean z = cursorO2.getInt(iO19) != 0;
                        boolean z2 = cursorO2.getInt(iO20) != 0;
                        byte[] blob = cursorO2.isNull(iO21) ? null : cursorO2.getBlob(iO21);
                        if (blob != null) {
                            i = iO14;
                            Protos.MessageElements messageElements = new Protos.MessageElements();
                            gr8.mergeFrom(messageElements, blob);
                            listA = gp8.a(messageElements);
                        } else {
                            i = iO14;
                            listA = list;
                        }
                        arrayList.add(new hdc(string, string2, string3, i4, enumSetM, z, z2, listA, cursorO2.isNull(iO22) ? null : Long.valueOf(cursorO2.getLong(iO22)), kjd.t(cursorO2.isNull(iO23) ? null : cursorO2.getBlob(iO23)), kjd.v(cursorO2.isNull(iO24) ? null : cursorO2.getBlob(iO24)), kjd.u(cursorO2.isNull(iO25) ? null : cursorO2.getBlob(iO25)), cursorO2.getInt(iO26) != 0));
                        iO14 = i;
                    }
                    return arrayList;
                } finally {
                    cursorO2.close();
                }
            case 1:
                Cursor cursorO3 = udcVar.a.o(pecVar3, null);
                try {
                    iO = gp0.o(cursorO3, "id");
                    iO2 = gp0.o(cursorO3, "title");
                    iO3 = gp0.o(cursorO3, "emoji");
                    iO4 = gp0.o(cursorO3, "order");
                    iO5 = gp0.o(cursorO3, "filters");
                    iO6 = gp0.o(cursorO3, "isHiddenForAllFolder");
                    iO7 = gp0.o(cursorO3, "hideIfEmpty");
                    iO8 = gp0.o(cursorO3, "elements");
                    iO9 = gp0.o(cursorO3, "creatorId");
                    iO10 = gp0.o(cursorO3, "filterSubjects");
                    iO11 = gp0.o(cursorO3, "widgets");
                    iO12 = gp0.o(cursorO3, "options");
                    iO13 = gp0.o(cursorO3, "isRemoved");
                    pecVar = pecVar3;
                } catch (Throwable th) {
                    th = th;
                    pecVar = pecVar3;
                }
                try {
                    ArrayList arrayList2 = new ArrayList(cursorO3.getCount());
                    while (cursorO3.moveToNext()) {
                        String string4 = cursorO3.isNull(iO) ? null : cursorO3.getString(iO);
                        String string5 = cursorO3.isNull(iO2) ? null : cursorO3.getString(iO2);
                        String string6 = cursorO3.isNull(iO3) ? null : cursorO3.getString(iO3);
                        int i5 = cursorO3.getInt(iO4);
                        EnumSet enumSetM2 = kjd.M(cursorO3.isNull(iO5) ? null : cursorO3.getString(iO5));
                        boolean z3 = cursorO3.getInt(iO6) != 0;
                        boolean z4 = cursorO3.getInt(iO7) != 0;
                        byte[] blob2 = cursorO3.isNull(iO8) ? null : cursorO3.getBlob(iO8);
                        if (blob2 != null) {
                            i2 = iO;
                            Protos.MessageElements messageElements2 = new Protos.MessageElements();
                            gr8.mergeFrom(messageElements2, blob2);
                            listA2 = gp8.a(messageElements2);
                        } else {
                            i2 = iO;
                            listA2 = list;
                        }
                        arrayList2.add(new hdc(string4, string5, string6, i5, enumSetM2, z3, z4, listA2, cursorO3.isNull(iO9) ? null : Long.valueOf(cursorO3.getLong(iO9)), kjd.t(cursorO3.isNull(iO10) ? null : cursorO3.getBlob(iO10)), kjd.v(cursorO3.isNull(iO11) ? null : cursorO3.getBlob(iO11)), kjd.u(cursorO3.isNull(iO12) ? null : cursorO3.getBlob(iO12)), cursorO3.getInt(iO13) != 0));
                        iO = i2;
                    }
                    cursorO3.close();
                    pecVar.m();
                    return arrayList2;
                } catch (Throwable th2) {
                    th = th2;
                    cursorO3.close();
                    pecVar.m();
                    throw th;
                }
            case 2:
                Cursor cursorO4 = udcVar.a.o(pecVar3, null);
                try {
                    int iO27 = gp0.o(cursorO4, "id");
                    int iO28 = gp0.o(cursorO4, "title");
                    int iO29 = gp0.o(cursorO4, "emoji");
                    int iO30 = gp0.o(cursorO4, "order");
                    int iO31 = gp0.o(cursorO4, "filters");
                    int iO32 = gp0.o(cursorO4, "isHiddenForAllFolder");
                    int iO33 = gp0.o(cursorO4, "hideIfEmpty");
                    int iO34 = gp0.o(cursorO4, "elements");
                    int iO35 = gp0.o(cursorO4, "creatorId");
                    int iO36 = gp0.o(cursorO4, "filterSubjects");
                    int iO37 = gp0.o(cursorO4, "widgets");
                    int iO38 = gp0.o(cursorO4, "options");
                    int iO39 = gp0.o(cursorO4, "isRemoved");
                    pecVar2 = pecVar3;
                    try {
                        ArrayList arrayList3 = new ArrayList(cursorO4.getCount());
                        while (cursorO4.moveToNext()) {
                            String string7 = cursorO4.isNull(iO27) ? null : cursorO4.getString(iO27);
                            String string8 = cursorO4.isNull(iO28) ? null : cursorO4.getString(iO28);
                            String string9 = cursorO4.isNull(iO29) ? null : cursorO4.getString(iO29);
                            int i6 = cursorO4.getInt(iO30);
                            EnumSet enumSetM3 = kjd.M(cursorO4.isNull(iO31) ? null : cursorO4.getString(iO31));
                            boolean z5 = cursorO4.getInt(iO32) != 0;
                            boolean z6 = cursorO4.getInt(iO33) != 0;
                            byte[] blob3 = cursorO4.isNull(iO34) ? null : cursorO4.getBlob(iO34);
                            if (blob3 != null) {
                                i3 = iO27;
                                Protos.MessageElements messageElements3 = new Protos.MessageElements();
                                gr8.mergeFrom(messageElements3, blob3);
                                listA3 = gp8.a(messageElements3);
                            } else {
                                i3 = iO27;
                                listA3 = list;
                            }
                            arrayList3.add(new hdc(string7, string8, string9, i6, enumSetM3, z5, z6, listA3, cursorO4.isNull(iO35) ? null : Long.valueOf(cursorO4.getLong(iO35)), kjd.t(cursorO4.isNull(iO36) ? null : cursorO4.getBlob(iO36)), kjd.v(cursorO4.isNull(iO37) ? null : cursorO4.getBlob(iO37)), kjd.u(cursorO4.isNull(iO38) ? null : cursorO4.getBlob(iO38)), cursorO4.getInt(iO39) != 0));
                            iO27 = i3;
                        }
                        cursorO4.close();
                        pecVar2.m();
                        return arrayList3;
                    } catch (Throwable th3) {
                        th = th3;
                        cursorO4.close();
                        pecVar2.m();
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    pecVar2 = pecVar3;
                }
            case 3:
                cursorO = udcVar.a.o(pecVar3, null);
                try {
                    return (!cursorO.moveToFirst() || cursorO.isNull(0)) ? null : Long.valueOf(cursorO.getLong(0));
                } finally {
                }
            default:
                cursorO = udcVar.a.o(pecVar3, null);
                try {
                    return (!cursorO.moveToFirst() || cursorO.isNull(0)) ? null : cursorO.getBlob(0);
                } finally {
                }
        }
    }

    public void finalize() throws Throwable {
        switch (this.a) {
            case 0:
                this.b.m();
                break;
            default:
                super.finalize();
                break;
        }
    }
}
