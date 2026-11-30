package com.astryxion.carpentersblocks.proxy;

import java.io.InputStream;
import net.minecraft.locale.Language;

public class CommonProxy {
   public void preInit() {
      this.injectLanguageFallback("en_us");
   }

   private void injectLanguageFallback(String lang) {
      try {
         InputStream is = this.getClass().getResourceAsStream("/assets/carpentersblocks/lang/" + lang + ".lang");
         Throwable var3 = null;

         try {
            if (is != null) {
               Language.getInstance();
               is.close();
               is = null;
            }
         } catch (Throwable var13) {
            var3 = var13;
            throw var13;
         } finally {
            if (is != null) {
               if (var3 != null) {
                  try {
                     is.close();
                  } catch (Throwable var12) {
                     var3.addSuppressed(var12);
                  }
               } else {
                  is.close();
               }
            }

         }
      } catch (Throwable var15) {
      }

   }

   public void init() {
   }

   public void postInit() {
   }
}

