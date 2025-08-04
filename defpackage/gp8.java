package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public abstract class gp8 {
    public static final /* synthetic */ int a = 0;

    public static ArrayList a(Protos.MessageElements messageElements) {
        ep8 ep8Var;
        ep8 ep8Var2;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (true) {
            Protos.MessageElement[] messageElementArr = messageElements.elements;
            if (i >= messageElementArr.length) {
                return arrayList;
            }
            Protos.MessageElement messageElement = messageElementArr[i];
            int i2 = messageElement.type;
            Map mapSingletonMap = null;
            switch (i2) {
                case 0:
                    ep8Var = ep8.a;
                    ep8Var2 = ep8Var;
                    break;
                case 1:
                    ep8Var = ep8.b;
                    ep8Var2 = ep8Var;
                    break;
                case 2:
                    ep8Var = ep8.o;
                    ep8Var2 = ep8Var;
                    break;
                case 3:
                    ep8Var = ep8.c;
                    ep8Var2 = ep8Var;
                    break;
                case 4:
                    ep8Var = ep8.X;
                    ep8Var2 = ep8Var;
                    break;
                case 5:
                    ep8Var = ep8.Y;
                    ep8Var2 = ep8Var;
                    break;
                case 6:
                    ep8Var = ep8.Z;
                    ep8Var2 = ep8Var;
                    break;
                case 7:
                    ep8Var = ep8.x0;
                    ep8Var2 = ep8Var;
                    break;
                case 8:
                    ep8Var = ep8.y0;
                    ep8Var2 = ep8Var;
                    break;
                case 9:
                    ep8Var = ep8.w0;
                    ep8Var2 = ep8Var;
                    break;
                case 10:
                    ep8Var = ep8.z0;
                    ep8Var2 = ep8Var;
                    break;
                default:
                    Locale locale = Locale.ENGLISH;
                    udd.s("gp8", "Unknown protoElement type = " + i2, null);
                    ep8Var2 = null;
                    break;
            }
            long j = messageElement.entityId;
            String str = TextUtils.isEmpty(messageElement.entityName) ? null : messageElement.entityName;
            int i3 = messageElement.from;
            int i4 = messageElement.length;
            Protos.MessageElement.LinkAttributes linkAttributes = messageElement.linkAttributes;
            if (linkAttributes != null) {
                mapSingletonMap = Collections.singletonMap("url", linkAttributes.url);
            }
            arrayList.add(new fp8(j, str, ep8Var2, i3, i4, mapSingletonMap));
            i++;
        }
    }

    public static byte[] b(List list) {
        return gr8.toByteArray(c(list));
    }

    public static Protos.MessageElements c(List list) {
        Protos.MessageElements messageElements = new Protos.MessageElements();
        messageElements.elements = new Protos.MessageElement[list.size()];
        for (int i = 0; i < list.size(); i++) {
            fp8 fp8Var = (fp8) list.get(i);
            Protos.MessageElement messageElement = new Protos.MessageElement();
            messageElement.entityId = fp8Var.a;
            byte[] bArr = b.a;
            String str = fp8Var.b;
            if (str == null) {
                str = "";
            }
            messageElement.entityName = str;
            messageElement.from = fp8Var.d;
            messageElement.length = fp8Var.e;
            switch (fp8Var.c.ordinal()) {
                case 0:
                    messageElement.type = 0;
                    break;
                case 1:
                    messageElement.type = 1;
                    break;
                case 2:
                    messageElement.type = 3;
                    break;
                case 3:
                    messageElement.type = 2;
                    break;
                case 4:
                    messageElement.type = 4;
                    break;
                case 5:
                    messageElement.type = 5;
                    Map map = fp8Var.f;
                    if (!map.containsKey("url")) {
                        throw new IllegalStateException("There are not enough attributes for the type = LINK");
                    }
                    Protos.MessageElement.LinkAttributes linkAttributes = new Protos.MessageElement.LinkAttributes();
                    messageElement.linkAttributes = linkAttributes;
                    linkAttributes.url = (String) map.get("url");
                    break;
                case 6:
                    messageElement.type = 6;
                    break;
                case 7:
                    messageElement.type = 9;
                    break;
                case 8:
                    messageElement.type = 7;
                    break;
                case 9:
                    messageElement.type = 8;
                    break;
                case 10:
                    messageElement.type = 10;
                    break;
            }
            messageElements.elements[i] = messageElement;
        }
        return messageElements;
    }
}
