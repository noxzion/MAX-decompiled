package defpackage;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.database.MatrixCursor;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class auf implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ Object c;

    public /* synthetic */ auf(Object obj, pec pecVar, int i) {
        this.a = i;
        this.c = obj;
        this.b = pecVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                buf bufVar = (buf) this.c;
                aec aecVar = (aec) bufVar.a;
                aecVar.c();
                try {
                    Cursor cursorO = aecVar.o(this.b, null);
                    if (cursorO instanceof AbstractWindowedCursor) {
                        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorO;
                        int count = abstractWindowedCursor.getCount();
                        if ((abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count) {
                            try {
                                MatrixCursor matrixCursor = new MatrixCursor(cursorO.getColumnNames(), cursorO.getCount());
                                while (cursorO.moveToNext()) {
                                    Object[] objArr = new Object[cursorO.getColumnCount()];
                                    int columnCount = cursorO.getColumnCount();
                                    for (int i = 0; i < columnCount; i++) {
                                        int type = cursorO.getType(i);
                                        if (type == 0) {
                                            objArr[i] = null;
                                        } else if (type == 1) {
                                            objArr[i] = Long.valueOf(cursorO.getLong(i));
                                        } else if (type == 2) {
                                            objArr[i] = Double.valueOf(cursorO.getDouble(i));
                                        } else if (type == 3) {
                                            objArr[i] = cursorO.getString(i);
                                        } else {
                                            if (type != 4) {
                                                throw new IllegalStateException();
                                            }
                                            objArr[i] = cursorO.getBlob(i);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                urd.l(cursorO, null);
                                cursorO = matrixCursor;
                            } finally {
                            }
                        }
                    }
                    try {
                        yr yrVar = new yr(0);
                        yr yrVar2 = new yr(0);
                        while (cursorO.moveToNext()) {
                            String string = cursorO.getString(0);
                            if (((ArrayList) yrVar.get(string)) == null) {
                                yrVar.put(string, new ArrayList());
                            }
                            String string2 = cursorO.getString(0);
                            if (((ArrayList) yrVar2.get(string2)) == null) {
                                yrVar2.put(string2, new ArrayList());
                            }
                        }
                        cursorO.moveToPosition(-1);
                        bufVar.b(yrVar);
                        bufVar.a(yrVar2);
                        ArrayList arrayList = new ArrayList(cursorO.getCount());
                        while (cursorO.moveToNext()) {
                            String string3 = cursorO.isNull(0) ? null : cursorO.getString(0);
                            ctf ctfVarT = wx3.t(cursorO.getInt(1));
                            zy3 zy3VarA = zy3.a(cursorO.isNull(2) ? null : cursorO.getBlob(2));
                            int i2 = cursorO.getInt(3);
                            int i3 = cursorO.getInt(4);
                            ArrayList arrayList2 = (ArrayList) yrVar.get(cursorO.getString(0));
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            ArrayList arrayList3 = arrayList2;
                            ArrayList arrayList4 = (ArrayList) yrVar2.get(cursorO.getString(0));
                            if (arrayList4 == null) {
                                arrayList4 = new ArrayList();
                            }
                            arrayList.add(new ytf(string3, ctfVarT, zy3VarA, i2, i3, arrayList3, arrayList4));
                        }
                        aecVar.r();
                        cursorO.close();
                        return arrayList;
                    } finally {
                        cursorO.close();
                    }
                } finally {
                    aecVar.l();
                }
            default:
                c3f c3fVar = null;
                Cursor cursorO2 = ((e3f) this.c).a.o(this.b, null);
                try {
                    int iO = gp0.o(cursorO2, "finished");
                    int iO2 = gp0.o(cursorO2, "prepared_path");
                    int iO3 = gp0.o(cursorO2, "result_path");
                    int iO4 = gp0.o(cursorO2, "source_uri");
                    int iO5 = gp0.o(cursorO2, "quality");
                    int iO6 = gp0.o(cursorO2, "start_trim_position");
                    int iO7 = gp0.o(cursorO2, "end_trim_position");
                    int iO8 = gp0.o(cursorO2, "mute");
                    if (cursorO2.moveToFirst()) {
                        b3f b3fVar = new b3f();
                        if (cursorO2.isNull(iO4)) {
                            b3fVar.a = null;
                        } else {
                            b3fVar.a = cursorO2.getString(iO4);
                        }
                        b3fVar.b = qjb.values()[(cursorO2.isNull(iO5) ? null : Integer.valueOf(cursorO2.getInt(iO5))).intValue()];
                        b3fVar.c = cursorO2.getFloat(iO6);
                        b3fVar.d = cursorO2.getFloat(iO7);
                        b3fVar.e = cursorO2.getInt(iO8) != 0;
                        c3f c3fVar2 = new c3f();
                        c3fVar2.b = cursorO2.getInt(iO) != 0;
                        if (cursorO2.isNull(iO2)) {
                            c3fVar2.c = null;
                        } else {
                            c3fVar2.c = cursorO2.getString(iO2);
                        }
                        if (cursorO2.isNull(iO3)) {
                            c3fVar2.d = null;
                        } else {
                            c3fVar2.d = cursorO2.getString(iO3);
                        }
                        c3fVar2.a = b3fVar;
                        c3fVar = c3fVar2;
                    }
                    cursorO2.close();
                    return c3fVar;
                } finally {
                    cursorO2.close();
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
