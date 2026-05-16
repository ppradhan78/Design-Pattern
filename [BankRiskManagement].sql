USE [BankRiskManagement]
GO
/****** Object:  Table [dbo].[AuditLogs]    Script Date: 5/17/2026 12:39:34 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[AuditLogs](
	[AuditId] [bigint] IDENTITY(1,1) NOT NULL,
	[EntityName] [varchar](100) NULL,
	[EntityId] [bigint] NULL,
	[ActionType] [varchar](50) NULL,
	[OldValue] [varchar](max) NULL,
	[NewValue] [varchar](max) NULL,
	[ActionBy] [varchar](100) NULL,
	[ActionDate] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[AuditId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY] TEXTIMAGE_ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Complaints]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Complaints](
	[ComplaintId] [bigint] IDENTITY(1,1) NOT NULL,
	[CustomerId] [bigint] NOT NULL,
	[ComplaintType] [varchar](100) NULL,
	[ComplaintDescription] [varchar](1000) NULL,
	[PriorityLevel] [varchar](20) NULL,
	[ComplaintStatus] [varchar](50) NULL,
	[ResolutionRemarks] [varchar](1000) NULL,
	[CreatedDate] [datetime] NULL,
	[UpdatedDate] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[ComplaintId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[CreditScores]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[CreditScores](
	[CreditScoreId] [bigint] IDENTITY(1,1) NOT NULL,
	[CustomerId] [bigint] NOT NULL,
	[CreditScore] [int] NOT NULL,
	[BureauName] [varchar](100) NULL,
	[BureauStatus] [varchar](50) NULL,
	[LastUpdatedDate] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[CreditScoreId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Customers]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Customers](
	[CustomerId] [bigint] IDENTITY(1,1) NOT NULL,
	[CustomerCode] [varchar](50) NOT NULL,
	[CustomerName] [varchar](150) NOT NULL,
	[AccountNumber] [varchar](50) NOT NULL,
	[CustomerType] [varchar](50) NULL,
	[MobileNumber] [varchar](20) NULL,
	[EmailAddress] [varchar](150) NULL,
	[DateOfBirth] [date] NULL,
	[KycStatus] [varchar](20) NULL,
	[CreatedDate] [datetime] NULL,
	[UpdatedDate] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[CustomerId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[FraudAlerts]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[FraudAlerts](
	[FraudAlertId] [bigint] IDENTITY(1,1) NOT NULL,
	[CustomerId] [bigint] NOT NULL,
	[AlertType] [varchar](100) NULL,
	[RiskScore] [int] NULL,
	[SuspiciousActivity] [bit] NULL,
	[AlertStatus] [varchar](50) NULL,
	[Remarks] [varchar](500) NULL,
	[CreatedDate] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[FraudAlertId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[loan_risk_assessment]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[loan_risk_assessment](
	[id] [bigint] IDENTITY(1,1) NOT NULL,
	[customerId] [bigint] NULL,
	[customerName] [varchar](100) NULL,
	[loanAmount] [decimal](18, 2) NULL,
	[riskScore] [int] NULL,
	[riskStatus] [varchar](30) NULL,
	[createdAt] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[risk_audit]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[risk_audit](
	[id] [bigint] IDENTITY(1,1) NOT NULL,
	[customerName] [varchar](255) NULL,
	[transactionAmount] [decimal](18, 2) NULL,
	[riskType] [varchar](50) NULL,
	[riskResult] [varchar](255) NULL,
PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[risk_audits]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[risk_audits](
	[id] [bigint] IDENTITY(1,1) NOT NULL,
	[customerId] [varchar](50) NULL,
	[riskType] [varchar](50) NULL,
	[riskScore] [decimal](10, 2) NULL,
	[decision] [varchar](20) NULL,
	[createdAt] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[risk_dashboard]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[risk_dashboard](
	[id] [bigint] NOT NULL,
	[customerName] [varchar](100) NULL,
	[loanAmount] [decimal](18, 2) NULL,
	[riskScore] [int] NULL,
	[riskStatus] [varchar](30) NULL,
PRIMARY KEY CLUSTERED 
(
	[id] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[RiskAssessments]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[RiskAssessments](
	[RiskAssessmentId] [bigint] IDENTITY(1,1) NOT NULL,
	[CustomerId] [bigint] NOT NULL,
	[TotalTransactionAmount] [decimal](18, 2) NULL,
	[FraudAlertCount] [int] NULL,
	[ComplaintCount] [int] NULL,
	[CreditScore] [int] NULL,
	[RiskLevel] [varchar](20) NULL,
	[Remarks] [varchar](1000) NULL,
	[AssessedDate] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[RiskAssessmentId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
/****** Object:  Table [dbo].[Transactions]    Script Date: 5/17/2026 12:39:35 AM ******/
SET ANSI_NULLS ON
GO
SET QUOTED_IDENTIFIER ON
GO
CREATE TABLE [dbo].[Transactions](
	[TransactionId] [bigint] IDENTITY(1,1) NOT NULL,
	[CustomerId] [bigint] NOT NULL,
	[TransactionReference] [varchar](100) NOT NULL,
	[TransactionAmount] [decimal](18, 2) NOT NULL,
	[TransactionType] [varchar](50) NULL,
	[TransactionStatus] [varchar](50) NULL,
	[TransactionCountry] [varchar](100) NULL,
	[IsInternational] [bit] NULL,
	[IsFailed] [bit] NULL,
	[CreatedDate] [datetime] NULL,
PRIMARY KEY CLUSTERED 
(
	[TransactionId] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
) ON [PRIMARY]
GO
SET IDENTITY_INSERT [dbo].[Complaints] ON 
GO
INSERT [dbo].[Complaints] ([ComplaintId], [CustomerId], [ComplaintType], [ComplaintDescription], [PriorityLevel], [ComplaintStatus], [ResolutionRemarks], [CreatedDate], [UpdatedDate]) VALUES (1, 1, N'Unauthorized Transaction', N'Money deducted unexpectedly', N'HIGH', N'OPEN', NULL, CAST(N'2026-05-16T19:07:49.550' AS DateTime), CAST(N'2026-05-16T19:07:49.550' AS DateTime))
GO
SET IDENTITY_INSERT [dbo].[Complaints] OFF
GO
SET IDENTITY_INSERT [dbo].[CreditScores] ON 
GO
INSERT [dbo].[CreditScores] ([CreditScoreId], [CustomerId], [CreditScore], [BureauName], [BureauStatus], [LastUpdatedDate]) VALUES (1, 1, 580, N'CIBIL', N'RISK', CAST(N'2026-05-16T19:08:13.553' AS DateTime))
GO
SET IDENTITY_INSERT [dbo].[CreditScores] OFF
GO
SET IDENTITY_INSERT [dbo].[Customers] ON 
GO
INSERT [dbo].[Customers] ([CustomerId], [CustomerCode], [CustomerName], [AccountNumber], [CustomerType], [MobileNumber], [EmailAddress], [DateOfBirth], [KycStatus], [CreatedDate], [UpdatedDate]) VALUES (1, N'CUST1001', N'Prasanta Pradhan', N'ACC10001', N'PREMIUM', N'9876543210', N'prasanta@gmail.com', NULL, N'COMPLETED', CAST(N'2026-05-16T19:06:54.657' AS DateTime), CAST(N'2026-05-16T19:06:54.657' AS DateTime))
GO
SET IDENTITY_INSERT [dbo].[Customers] OFF
GO
SET IDENTITY_INSERT [dbo].[FraudAlerts] ON 
GO
INSERT [dbo].[FraudAlerts] ([FraudAlertId], [CustomerId], [AlertType], [RiskScore], [SuspiciousActivity], [AlertStatus], [Remarks], [CreatedDate]) VALUES (1, 1, N'Large International Transfer', 85, 1, N'OPEN', N'Suspicious wire transfer detected', CAST(N'2026-05-16T19:07:29.993' AS DateTime))
GO
SET IDENTITY_INSERT [dbo].[FraudAlerts] OFF
GO
SET IDENTITY_INSERT [dbo].[loan_risk_assessment] ON 
GO
INSERT [dbo].[loan_risk_assessment] ([id], [customerId], [customerName], [loanAmount], [riskScore], [riskStatus], [createdAt]) VALUES (1, 101, N'John', CAST(2000000.00 AS Decimal(18, 2)), 85, N'HIGH_RISK', CAST(N'2026-05-17T00:36:17.543' AS DateTime))
GO
SET IDENTITY_INSERT [dbo].[loan_risk_assessment] OFF
GO
SET IDENTITY_INSERT [dbo].[risk_audit] ON 
GO
INSERT [dbo].[risk_audit] ([id], [customerName], [transactionAmount], [riskType], [riskResult]) VALUES (1, N'John', CAST(2500000.00 AS Decimal(18, 2)), N'AML', N'AML ALERT GENERATED')
GO
INSERT [dbo].[risk_audit] ([id], [customerName], [transactionAmount], [riskType], [riskResult]) VALUES (2, N'John', CAST(2500000.00 AS Decimal(18, 2)), N'CREDIT', N'HIGH CREDIT RISK')
GO
SET IDENTITY_INSERT [dbo].[risk_audit] OFF
GO
SET IDENTITY_INSERT [dbo].[risk_audits] ON 
GO
INSERT [dbo].[risk_audits] ([id], [customerId], [riskType], [riskScore], [decision], [createdAt]) VALUES (1, N'C101', N'LOAN', CAST(80.00 AS Decimal(10, 2)), N'HIGH_RISK', CAST(N'2026-05-16T23:56:36.427' AS DateTime))
GO
SET IDENTITY_INSERT [dbo].[risk_audits] OFF
GO
SET IDENTITY_INSERT [dbo].[Transactions] ON 
GO
INSERT [dbo].[Transactions] ([TransactionId], [CustomerId], [TransactionReference], [TransactionAmount], [TransactionType], [TransactionStatus], [TransactionCountry], [IsInternational], [IsFailed], [CreatedDate]) VALUES (1, 1, N'TXN1001', CAST(250000.00 AS Decimal(18, 2)), N'NEFT', N'SUCCESS', N'India', 0, 0, CAST(N'2026-05-16T19:07:09.167' AS DateTime))
GO
INSERT [dbo].[Transactions] ([TransactionId], [CustomerId], [TransactionReference], [TransactionAmount], [TransactionType], [TransactionStatus], [TransactionCountry], [IsInternational], [IsFailed], [CreatedDate]) VALUES (2, 1, N'TXN1002', CAST(500000.00 AS Decimal(18, 2)), N'WIRE', N'FAILED', N'UAE', 1, 1, CAST(N'2026-05-16T19:07:09.167' AS DateTime))
GO
SET IDENTITY_INSERT [dbo].[Transactions] OFF
GO
SET ANSI_PADDING ON
GO
/****** Object:  Index [UQ__Customer__06678521F15B4B7B]    Script Date: 5/17/2026 12:39:35 AM ******/
ALTER TABLE [dbo].[Customers] ADD UNIQUE NONCLUSTERED 
(
	[CustomerCode] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, SORT_IN_TEMPDB = OFF, IGNORE_DUP_KEY = OFF, ONLINE = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
GO
SET ANSI_PADDING ON
GO
/****** Object:  Index [UQ__Customer__BE2ACD6F994C3836]    Script Date: 5/17/2026 12:39:35 AM ******/
ALTER TABLE [dbo].[Customers] ADD UNIQUE NONCLUSTERED 
(
	[AccountNumber] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, SORT_IN_TEMPDB = OFF, IGNORE_DUP_KEY = OFF, ONLINE = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON, OPTIMIZE_FOR_SEQUENTIAL_KEY = OFF) ON [PRIMARY]
GO
ALTER TABLE [dbo].[AuditLogs] ADD  DEFAULT (getdate()) FOR [ActionDate]
GO
ALTER TABLE [dbo].[Complaints] ADD  DEFAULT (getdate()) FOR [CreatedDate]
GO
ALTER TABLE [dbo].[Complaints] ADD  DEFAULT (getdate()) FOR [UpdatedDate]
GO
ALTER TABLE [dbo].[CreditScores] ADD  DEFAULT (getdate()) FOR [LastUpdatedDate]
GO
ALTER TABLE [dbo].[Customers] ADD  DEFAULT (getdate()) FOR [CreatedDate]
GO
ALTER TABLE [dbo].[Customers] ADD  DEFAULT (getdate()) FOR [UpdatedDate]
GO
ALTER TABLE [dbo].[FraudAlerts] ADD  DEFAULT ((0)) FOR [SuspiciousActivity]
GO
ALTER TABLE [dbo].[FraudAlerts] ADD  DEFAULT (getdate()) FOR [CreatedDate]
GO
ALTER TABLE [dbo].[loan_risk_assessment] ADD  DEFAULT (getdate()) FOR [createdAt]
GO
ALTER TABLE [dbo].[risk_audits] ADD  DEFAULT (getdate()) FOR [createdAt]
GO
ALTER TABLE [dbo].[RiskAssessments] ADD  DEFAULT (getdate()) FOR [AssessedDate]
GO
ALTER TABLE [dbo].[Transactions] ADD  DEFAULT ((0)) FOR [IsInternational]
GO
ALTER TABLE [dbo].[Transactions] ADD  DEFAULT ((0)) FOR [IsFailed]
GO
ALTER TABLE [dbo].[Transactions] ADD  DEFAULT (getdate()) FOR [CreatedDate]
GO
ALTER TABLE [dbo].[Complaints]  WITH CHECK ADD  CONSTRAINT [FK_Complaints_Customers] FOREIGN KEY([CustomerId])
REFERENCES [dbo].[Customers] ([CustomerId])
GO
ALTER TABLE [dbo].[Complaints] CHECK CONSTRAINT [FK_Complaints_Customers]
GO
ALTER TABLE [dbo].[CreditScores]  WITH CHECK ADD  CONSTRAINT [FK_CreditScores_Customers] FOREIGN KEY([CustomerId])
REFERENCES [dbo].[Customers] ([CustomerId])
GO
ALTER TABLE [dbo].[CreditScores] CHECK CONSTRAINT [FK_CreditScores_Customers]
GO
ALTER TABLE [dbo].[FraudAlerts]  WITH CHECK ADD  CONSTRAINT [FK_FraudAlerts_Customers] FOREIGN KEY([CustomerId])
REFERENCES [dbo].[Customers] ([CustomerId])
GO
ALTER TABLE [dbo].[FraudAlerts] CHECK CONSTRAINT [FK_FraudAlerts_Customers]
GO
ALTER TABLE [dbo].[RiskAssessments]  WITH CHECK ADD  CONSTRAINT [FK_RiskAssessments_Customers] FOREIGN KEY([CustomerId])
REFERENCES [dbo].[Customers] ([CustomerId])
GO
ALTER TABLE [dbo].[RiskAssessments] CHECK CONSTRAINT [FK_RiskAssessments_Customers]
GO
ALTER TABLE [dbo].[Transactions]  WITH CHECK ADD  CONSTRAINT [FK_Transactions_Customers] FOREIGN KEY([CustomerId])
REFERENCES [dbo].[Customers] ([CustomerId])
GO
ALTER TABLE [dbo].[Transactions] CHECK CONSTRAINT [FK_Transactions_Customers]
GO
