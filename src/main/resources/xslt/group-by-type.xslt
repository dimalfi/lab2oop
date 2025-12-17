<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0"
      xmlns:xsl="http://www.w3.org/1999/XSL/Transform">

  <xsl:output method="xml" indent="yes"/>

  <!-- Group weapons by <type> (like the example in the lab) -->
  <xsl:key name="byType" match="weapon" use="type"/>

  <xsl:template match="/Knife">
    <Knife>
      <xsl:for-each select="weapon[generate-id() = generate-id(key('byType', type)[1])]">
        <xsl:sort select="type"/>
        <xsl:variable name="t" select="type"/>
        <xsl:element name="{normalize-space($t)}">
          <xsl:for-each select="key('byType', $t)">
            <xsl:copy-of select="."/>
          </xsl:for-each>
        </xsl:element>
      </xsl:for-each>
    </Knife>
  </xsl:template>

</xsl:stylesheet>
